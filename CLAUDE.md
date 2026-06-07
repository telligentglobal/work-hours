# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build & Run Commands

```bash
# Build (produces target/work-hours.jar)
mvn clean package -DskipTests

# Run with dev profile (default)
mvn spring-boot:run

# Run with a specific profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod

# Run the packaged JAR
java -jar target/work-hours.jar

# Run tests
mvn test

# Run a single test class
mvn test -Dtest=AttendanceCronServiceTest
```

The app starts on port **1982** (dev) or **8081** (prod). OpenAPI UI is available at `/swagger-ui/index.html`.

## Architecture Overview

This is a single-service Spring Boot 3.4 / Java 21 application. There are no REST controllers — the entire purpose of the service is to run a scheduled batch job (`@Scheduled` cron) that processes biometric punch-clock data into computed work-hour summaries.

### Data Flow

```
checkinout (raw punches)
    └─► AttendanceCronService.runAttendanceBatch()  [every 1 min]
            ├── batch_job_state: watermark of last processed CheckInOut.id
            ├── PunchQueryRepository: JPA projection joining checkinout + emp_attendance + punch_handling_rules
            ├── punch_handling_rules: per-employee time-window config (shift/break ranges, min valid punches)
            └── writes to:
                    ├── emp_work_hour_details  (upsert by emp_id + punch_date)
                    └── daily_attendance       (upsert by enroll_id + work_date composite PK)
```

### Key Classes

- **`AttendanceCronService`** — the entire business logic lives here. Processes only rows with `id > lastProcessedId` (watermark pattern). For each affected `(enrollId, workDate)` pair, it runs two parallel computations:
  1. **`recomputeAndUpsert`** — simple first-in/last-out + break math → `daily_attendance`
  2. **`getListOfWorkHoursDetailsSpecifiedTimes`** — time-window classification of punches (shift start, break, shift end ranges from the rule) → `emp_work_hour_details`

- **`PunchHandlingRule`** — configures time windows (e.g. shift starts 07:00–09:00, break 12:00–13:00) and minimum valid punch count per employee group.

- **`EmpAttendance`** — links an employee (`emp_id`) to their `time_calculation_group` (FK to `punch_handling_rules`).

- **`BatchJobState`** — single row keyed by `"ATTENDANCE_BATCH"` that stores `last_processed_id` so the cron job only reprocesses new punches.

- **`PunchRow`** — Java record used as a JPQL projection DTO; carries punch data plus the resolved rule id and `timeCalculationMethod` from the join.

### Time Calculation Methods

`timeCalculationMethod` on `punch_handling_rules` drives routing:
- `"SHIFT_DURATION"` — collected but not yet fully implemented (populated in maps but no write logic)
- `"Specified Times"` — active path: punches are classified into shift-in / break / shift-out buckets based on time windows; work hours = checkout − checkin − break
- anything else / null → `WITHOUT_TIMECAL` — collected but not persisted

### Database

- MySQL on AWS RDS (`us-east-1`). Dev profile points at prod RDS (`telligent_service` DB). `ddl-auto: none`.
- Schema migrations are managed by **Liquibase** (disabled in dev, enabled in prod). Master changelog: `src/main/resources/db/changelog/db.changelog-master.yaml`.
- Logs written to `logs/application.log`.

### Profiles

| Profile | Port | DB | Liquibase |
|---------|------|----|-----------|
| `dev` (default) | 1982 | prod RDS / `telligent_service` | disabled |
| `prod` | 8081 | dev RDS / `sample` | enabled |
| `qa` | — | — | — |