package com.telligent.app;

import com.telligent.app.dto.EmpWorkHours;
import com.telligent.app.dto.PunchRow;
import com.telligent.app.dto.RunJob;
import com.telligent.app.model.*;
import com.telligent.app.repository.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.util.*;

@Service
public class AttendanceCronService {

    private static final String JOB_NAME = "ATTENDANCE_BATCH";

    // check types (change if your device uses other strings)
    private static final int IN = 0;
    private static final int OUT = 1;
    private static final int BREAK_IN = 2;
    private static final int BREAK_OUT = 3;

    private final CheckInOutRepository checkInOutRepository;
    private final DailyAttendanceRepository dailyAttendanceRepository;
    private final BatchJobStateRepository batchJobStateRepository;
    private final PunchHandlingRuleRepository punchHandlingRuleRepository;
    private final PunchQueryRepository punchQueryRepo;
    private final EmpWorkHourDetailsRepository  empWorkHourDetailsRepository;

    public AttendanceCronService(CheckInOutRepository checkRepo,
                                 DailyAttendanceRepository dailyRepo,
                                 BatchJobStateRepository stateRepo, PunchHandlingRuleRepository ruleRepo, PunchQueryRepository punchQueryRepo, EmpWorkHourDetailsRepository empWorkHourDetailsRepository) {
        this.checkInOutRepository = checkRepo;
        this.dailyAttendanceRepository = dailyRepo;
        this.batchJobStateRepository = stateRepo;
        this.punchHandlingRuleRepository = ruleRepo;
        this.punchQueryRepo = punchQueryRepo;
        this.empWorkHourDetailsRepository = empWorkHourDetailsRepository;
    }

    public static final String SHIFT_DURATION = "SHIFT_DURATION";
    public static final String SPECIFIED_TIMES = "Specified Times";
    public static final String WITHOUT_TIMECAL = "WITHOUT_TIMECAL";

    @Scheduled(cron = "0 */2 * * * *") // every 1 minute
    @Transactional
    public void runAttendanceBatch() throws ParseException {

        List<PunchHandlingRule> punchHandlingActiveRules = punchHandlingRuleRepository.findAllByIsActiveTrue();
        Map <Integer,PunchHandlingRule> punchHandlingRulesMap = getEmployeePunchRulesMap(punchHandlingActiveRules);

        BatchJobState batchJobState = batchJobStateRepository.findById(JOB_NAME)
                .orElseGet(() -> batchJobStateRepository.save(new BatchJobState(JOB_NAME, 0L)));

        long lastId = batchJobState.getLastProcessedId();
        System.out.println("** Start of Batch Running**** Last Processed ID: " + lastId);

        List<CheckInOut> newCheckInCheckOutRows = checkInOutRepository.findByIdGreaterThanOrderByIdAsc(lastId);
        if (newCheckInCheckOutRows.isEmpty()) return;

        long maxIdSeen = lastId;

        // collect affected (enrollId, workDate) keys to recompute
        Set<DailyAttendanceId> affected = new HashSet<>();
        for (CheckInOut row : newCheckInCheckOutRows) {
            maxIdSeen = Math.max(maxIdSeen, row.getId());
            affected.add(new DailyAttendanceId(row.getEnrollId(), row.getCheckTime().toLocalDate()));
        }

        // recompute each affected day from source punches (robust)
        for (DailyAttendanceId key : affected) {

            Map <String,Map <String,List<PunchRow>>>  mapofUsers = getCheckinCheckOutMap(new RunJob(lastId,key.getEnrollId()));
            Map <String,List<PunchRow>> shiftMapofUsers = mapofUsers.get(SHIFT_DURATION);
            Map <String,List<PunchRow>> specifiedMapofUsers = mapofUsers.get(SPECIFIED_TIMES);
            Map <String,List<PunchRow>> withoutTimeCalMethodMapofUsers = mapofUsers.get(WITHOUT_TIMECAL);
            Map <String,List<PunchRow>> listPuchDetailsByDateMapSpecified = getEmployeePunchDetailsMapByUseridSpecifiedTimes(specifiedMapofUsers, punchHandlingRulesMap);
            List<EmpWorkHours> listOfWorkHoursDetailsSpecified = getListOfWorkHoursDetailsSpecifiedTimes (listPuchDetailsByDateMapSpecified,punchHandlingRulesMap);
            List<EmpOverTimeWorkHoursDetails> empOverTimeWorkHoursDetailsList = new ArrayList<EmpOverTimeWorkHoursDetails>();
            String jobName= JOB_NAME;
            if(listOfWorkHoursDetailsSpecified.size() > 0) {
                saveWorkHoursDetails(listOfWorkHoursDetailsSpecified,jobName,"Iwa",empOverTimeWorkHoursDetailsList);
            }
            recomputeAndUpsert(key);
        }

        // watermark update after successful processing
        batchJobState.setLastProcessedId(maxIdSeen);
        batchJobStateRepository.save(batchJobState);
        System.out.println("** End of Batch Running****" );
    }

    public String saveWorkHoursDetails(List<EmpWorkHours> workHoursList,
                                       String jobName,
                                       String userName,
                                       List<EmpOverTimeWorkHoursDetails> empOverTimeWorkHourDetailsList) {
        if (workHoursList == null || workHoursList.isEmpty()) return "error:;No records to save";

        final int batchSize = 500;
        int count = 0;
        try {
            Date now = new Date();
            for (EmpWorkHours dto : workHoursList) {
                //EmpWorkHourDetails e = new EmpWorkHourDetails();

                EmpWorkHourDetails e =
                        empWorkHourDetailsRepository.findByEmpIdAndPunchDate(
                                dto.getEmpId(),
                                dto.getPunchDate()
                        ).stream().findFirst().orElse(new EmpWorkHourDetails());
                e.setJobName(jobName);
                e.setJobRunDate(now);
                e.setRunBy(userName);
                e.setEmpId(dto.getEmpId());
                e.setPunchDate(dto.getPunchDate());
                e.setCheckInTime(dto.getCheckInTime());
                e.setBreakOut(dto.getBreakOutTime());
                e.setBreakIn(dto.getBreakInTime());
                e.setBreakHours(dto.getBreakHours());
                e.setCheckOutTime(dto.getCheckOutTime());
                e.setNoOfValidPunches(dto.getNoOfValidPunches() != null ? dto.getNoOfValidPunches() : 0);
                e.setNoOfRejectedPunches(dto.getNoOfRejectedPunches() != null ? dto.getNoOfRejectedPunches() : 0);
                e.setWorkHours(dto.getWorkHours());
                e.setComments(dto.getComments());
                e.setStatus("Active");
                e.setShiftNo(dto.getShiftNo() != null ? dto.getShiftNo() : 1);
                String timeType = (dto.getTimeType() != null && !dto.getTimeType().isEmpty()) ? dto.getTimeType() : "WORK";
                e.setTimeType(timeType);
                e.setIsManual(dto.getIsManual());

                // populate overtime DTO list same as original logic
                EmpOverTimeWorkHoursDetails ot = new EmpOverTimeWorkHoursDetails();
                ot.setEmpId(dto.getEmpId());
                ot.setPunchDate(dto.getPunchDate());
                ot.setACTUAL_Start_TIME(dto.getCheckInTime());
                ot.setACTUAL_End_TIME(dto.getCheckOutTime());
                ot.setWorkHours(dto.getWorkHours());
                ot.setOvertimeSet(dto.getOvertimeSet());
                empOverTimeWorkHourDetailsList.add(ot);
                empWorkHourDetailsRepository.save(e);

                count++;
                if (count % batchSize == 0) {
                //    em.flush();
                  //  em.clear();
                }
            }
            // final flush
           // em.flush();
           // em.clear();

            return "success:;Details Save Successfully";
        } catch (Exception ex) {
            // transaction will rollback automatically
            ex.printStackTrace();
            return "error:;" + ex.getMessage();
        }
    }

    // java
    // java
    /*
    private Map<String, List<PunchRow>> mapExistingWorkHoursByEnrollAndDate(
            List<EmpWorkHourDetails> existingWorkHourDetails,
            int defaultPunchHandlingRuleId) {

        Map<String, List<PunchRow>> result = new HashMap<>();
        if (existingWorkHourDetails == null || existingWorkHourDetails.isEmpty()) return result;

        ZoneId zone = ZoneId.systemDefault();
        // track already added synthetic entries to avoid duplicates
        Set<String> seenKeys = new HashSet<>();

        for (EmpWorkHourDetails ew : existingWorkHourDetails) {
            if (ew == null) continue;

            String enrollId = ew.getEmpId() != null ? ew.getEmpId() : "unknown";
            LocalDate dateOnly;
            if (ew.getPunchDate() != null) {
                dateOnly = toLocalDate(ew.getPunchDate(), zone);
            } else if (ew.getCheckInTime() != null) {
                dateOnly = toLocalDate(ew.getCheckInTime(), zone);
            } else if (ew.getCheckOutTime() != null) {
                dateOnly = toLocalDate(ew.getCheckOutTime(), zone);
            } else {
                dateOnly = LocalDate.now(zone);
            }

            // keep key as enrollId-date to match other code that splits on '-'
            String key = enrollId + "-" + dateOnly.toString();
            List<PunchRow> list = result.computeIfAbsent(key, k -> new ArrayList<>());

            long rowId = ew.getId() != null ? ew.getId() : -1L;

            // helper lambda to attempt add a PunchRow only if not seen before
            java.util.function.BiConsumer<Integer, LocalDate> tryAdd = (checkType, ld) -> {
                if (ld == null) return;
                String uniq = enrollId + "|" + ld.toString() + "|" + checkType + "|" + rowId;
                if (seenKeys.add(uniq)) {
                    list.add(new PunchRow(rowId, enrollId, ld.atStartOfDay(), checkType, null, defaultPunchHandlingRuleId, SPECIFIED_TIMES));
                }
            };

            if (ew.getCheckInTime() != null) {
                LocalDate ld = toLocalDate(ew.getCheckInTime(), zone);
                tryAdd.accept(IN, ld);
            }
            if (ew.getBreakOut() != null) {
                LocalDate ld = toLocalDate(ew.getBreakOut(), zone);
                tryAdd.accept(BREAK_OUT, ld);
            }
            if (ew.getBreakIn() != null) {
                LocalDate ld = toLocalDate(ew.getBreakIn(), zone);
                tryAdd.accept(BREAK_IN, ld);
            }
            if (ew.getCheckOutTime() != null) {
                LocalDate ld = toLocalDate(ew.getCheckOutTime(), zone);
                tryAdd.accept(OUT, ld);
            }
        }

        return result;
    }
*/
    private LocalDate toLocalDate(Date date, ZoneId zone) {
        if (date == null) return null;
        // handle java.sql.Date which has a proper toLocalDate() method and avoids toInstant()
        if (date instanceof java.sql.Date sqlDate) {
            return sqlDate.toLocalDate();
        }
        // other Date subclasses (Timestamp, java.util.Date) -> use epoch millis
        return Instant.ofEpochMilli(date.getTime()).atZone(zone).toLocalDate();
    }

    // java
    private List<PunchRow> buildPunchRowsFromExistingWorkHourDetails(EmpWorkHourDetails existingWorkHourDetails, PunchRow punchRow) {
        List<PunchRow> result = new ArrayList<>();
        if (existingWorkHourDetails != null){PunchRow checkin = new PunchRow(1L, existingWorkHourDetails.getEmpId(), toLocalDateTime(existingWorkHourDetails.getCheckInTime(), ZoneId.systemDefault()), 0, punchRow.sn(), punchRow.punchHandlingRuleId(), punchRow.timeCalculationMethod());
        PunchRow breakout = new PunchRow(1L, existingWorkHourDetails.getEmpId(), toLocalDateTime(existingWorkHourDetails.getBreakOut(), ZoneId.systemDefault()), 2, punchRow.sn(), punchRow.punchHandlingRuleId(), punchRow.timeCalculationMethod());
        PunchRow breakin = new PunchRow(1L, existingWorkHourDetails.getEmpId(), toLocalDateTime(existingWorkHourDetails.getBreakIn(), ZoneId.systemDefault()), 3, punchRow.sn(), punchRow.punchHandlingRuleId(), punchRow.timeCalculationMethod());
        PunchRow checkout = new PunchRow(1L, existingWorkHourDetails.getEmpId(), toLocalDateTime(existingWorkHourDetails.getCheckOutTime(), ZoneId.systemDefault()), 1, punchRow.sn(), punchRow.punchHandlingRuleId(), punchRow.timeCalculationMethod());
        if (checkin.checkTime() != null)
        result.add(checkin);
        if (breakout.checkTime() != null)
        result.add(breakout);
        if (breakin.checkTime() != null)
        result.add(breakin);
        if (checkout.checkTime() != null)
        result.add(checkout);
    }
        return result;
    }

    public static LocalDateTime toLocalDateTime(Date date, ZoneId zone) {
        if (date == null) return null;
        return date.toInstant().atZone(zone).toLocalDateTime();
    }

    public List<EmpWorkHours>  getListOfWorkHoursDetailsSpecifiedTimes (Map <String,List<PunchRow> > listPuchDetailsByDateMap, Map <Integer,PunchHandlingRule> punchHandlingRulesMap) throws ParseException {
        List<EmpWorkHours> listOfWorkHoursDetails = new ArrayList<EmpWorkHours>();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        SimpleDateFormat formatterDate = new SimpleDateFormat("yyyy-MM-dd");
        EmpWorkHours empWorkHours = null;

        int shiftStartTimeFromHours = 0;
        int shiftStartTimeFromMinutes = 0;
        int shiftStartTimeToHours = 0;
        int shiftStartTimeToMinutes = 0;
        int breakStartTimeFromHours = 0;
        int breakStartTimeFromMinutes = 0;
        int breakStartTimeToHours = 0;
        int breakStartTimeToMinutes = 0;
        int shiftEndTimeFromHours = 0;
        int shiftEndTimeFromMinutes = 0;
        int shiftEndTimeToHours = 0;
        int shiftEndTimeToMinutes = 0;
        int minValidPunches = 0;
        String userid = null;
        for (Map.Entry<String,List<PunchRow>> entry:listPuchDetailsByDateMap.entrySet())
        {
            Date punchDate = null;
            Date shiftStartTimeFrom = null;
            Date shiftStartTimeTo = null;
            Date breakStartTimeFrom = null;
            Date breakStartTimeTo = null;
            Date shiftEndTimeFrom = null;
            Date shiftEndTimeTo = null;
            Date punchDateTime = null;

            List<PunchRow> listPuchDetails  = entry.getValue();
            int a = 1;

            int noOfValidPunches = 0;
            int noOfRejectedPunches = 0;
            ArrayList <Date> checkIns = new ArrayList<Date>();
            ArrayList <Date> checkOuts = new ArrayList<Date>();
            ArrayList <Date> breaks = new ArrayList<Date>();

            if(listPuchDetails.size()>0) {
                PunchRow punchDetails = listPuchDetails.get(0);
                String enrollId = punchDetails.enrollId();
                Date newPunchDate = toDateFromObject(punchDetails.checkTime());
                Optional<EmpWorkHourDetails> existingOpt =
                        empWorkHourDetailsRepository.findFirstByEmpIdAndPunchDateInRange(enrollId, newPunchDate);
                EmpWorkHourDetails details = existingOpt.orElse(null);
                if (details != null) {
                    List<PunchRow> existingPunchRowsList = buildPunchRowsFromExistingWorkHourDetails(details, punchDetails);
                    if (existingPunchRowsList.size() > 0)
                        listPuchDetails.addAll(existingPunchRowsList);
                }
            }
            listPuchDetails.sort(Comparator.comparing(PunchRow::checkTime));

            int size = listPuchDetails.size();
            for(PunchRow punchDetails : listPuchDetails) {
                minValidPunches = punchHandlingRulesMap.get(punchDetails.punchHandlingRuleId()).getMinNoOfValidPunches();
                String[] shiftStartFrom = punchHandlingRulesMap.get(punchDetails.punchHandlingRuleId()).getShiftStartTimeRangeFrom().split(":");
                shiftStartTimeFromHours = Integer.parseInt(shiftStartFrom[0]);
                shiftStartTimeFromMinutes = Integer.parseInt(shiftStartFrom[1]);
                String[] shiftStartTo = punchHandlingRulesMap.get(punchDetails.punchHandlingRuleId()).getShiftStartTimeRangeTo().split(":");
                shiftStartTimeToHours = Integer.parseInt(shiftStartTo[0]);
                shiftStartTimeToMinutes = Integer.parseInt(shiftStartTo[1]);
                String[] breakStartFrom = punchHandlingRulesMap.get(punchDetails.punchHandlingRuleId()).getBreakStartTimeRangeFrom().split(":");
                breakStartTimeFromHours = Integer.parseInt(breakStartFrom[0]);
                breakStartTimeFromMinutes = Integer.parseInt(breakStartFrom[1]);
                String[] breakStartTo = punchHandlingRulesMap.get(punchDetails.punchHandlingRuleId()).getBreakStartTimeRangeTo().split(":");
                breakStartTimeToHours = Integer.parseInt(breakStartTo[0]);
                breakStartTimeToMinutes = Integer.parseInt(breakStartTo[1]);
                String[] shiftEndFrom = punchHandlingRulesMap.get(punchDetails.punchHandlingRuleId()).getShiftEndTimeRangeFrom().split(":");
                shiftEndTimeFromHours = Integer.parseInt(shiftEndFrom[0]);
                shiftEndTimeFromMinutes = Integer.parseInt(shiftEndFrom[1]);
                String[] shiftEndTo = punchHandlingRulesMap.get(punchDetails.punchHandlingRuleId()).getShiftEndTimeRangeTo().split(":");
                shiftEndTimeToHours = Integer.parseInt(shiftEndTo[0]);
                shiftEndTimeToMinutes = Integer.parseInt(shiftEndTo[1]);

                //punchDate = formatter.parse(punchDetails.checkTime()+"");
                Date fullPunchDate = toDateFromObject(punchDetails.checkTime());
                if (a == 1) {
                   // punchDate = formatterDate.parse(punchDetails.checkTime()+"");
                   // punchDateTime = formatter.parse(punchDetails.checkTime()+"");
                    punchDate = truncateToDate(fullPunchDate); // date-only (start of day)
                    punchDateTime = fullPunchDate;
                    shiftStartTimeFrom = addHoursToDate(punchDate,shiftStartTimeFromHours,shiftStartTimeFromMinutes);
                    shiftStartTimeTo = addHoursToDate(punchDate,shiftStartTimeToHours,shiftStartTimeToMinutes);
                    breakStartTimeFrom = addHoursToDate(punchDate,breakStartTimeFromHours,breakStartTimeFromMinutes);
                    breakStartTimeTo = addHoursToDate(punchDate,breakStartTimeToHours,breakStartTimeToMinutes);
                    shiftEndTimeFrom = addHoursToDate(punchDate,shiftEndTimeFromHours,shiftEndTimeFromMinutes);
                    shiftEndTimeTo = addHoursToDate(punchDate,shiftEndTimeToHours,shiftEndTimeToMinutes);
                    empWorkHours = new EmpWorkHours();
                    empWorkHours.setEmpId(punchDetails.enrollId());
                    empWorkHours.setPunchDate(punchDate);
                    //empWorkHours.setIsManual(false);
                    empWorkHours.setTimeType("Specified Times");

                    if ((punchDateTime.after(shiftStartTimeFrom) || punchDateTime.equals(shiftStartTimeFrom)) && (punchDateTime.before(shiftStartTimeTo) || punchDateTime.equals(shiftStartTimeTo))) {
                        checkIns.add(punchDateTime);
                    } else if ((punchDateTime.after(breakStartTimeFrom) || punchDateTime.equals(breakStartTimeFrom)) && (punchDateTime.before(breakStartTimeTo) || punchDateTime.equals(breakStartTimeTo))){
                        breaks.add(punchDateTime);
                    }else if ((punchDateTime.after(shiftEndTimeFrom) || punchDateTime.equals(shiftEndTimeFrom)) && (punchDateTime.before(shiftEndTimeTo) || punchDateTime.equals(shiftEndTimeTo))){
                        checkOuts.add(punchDateTime);
                    }else {
                        noOfRejectedPunches = noOfRejectedPunches+1;
                    }
                    if (size == 1) {
                        if (checkIns.size() == 1) {
                            empWorkHours.setCheckInTime(checkIns.get(0));
                            empWorkHours.setNoOfValidPunches(1);
                        }
                        if (breaks.size() ==1) {
                            empWorkHours.setBreakOutTime(breaks.get(0));
                            empWorkHours.setNoOfValidPunches(1);
                        }
                        if (checkOuts.size() == 1) {
                            empWorkHours.setCheckOutTime(checkOuts.get(0));
                            empWorkHours.setNoOfValidPunches(1);
                        }
                        empWorkHours.setWorkHours(0);
                        if ((checkIns.size()+breaks.size()+checkOuts.size())  == 1)
                            empWorkHours.setComments("only one punch .");
                        listOfWorkHoursDetails.add(empWorkHours);
                    }
                }else {
                    if (a == size) {

                     //   punchDateTime = formatter.parse(punchDetails.checkTime()+"");
                        punchDateTime = fullPunchDate;
                        if ((punchDateTime.after(shiftStartTimeFrom) || punchDateTime.equals(shiftStartTimeFrom)) && (punchDateTime.before(shiftStartTimeTo) || punchDateTime.equals(shiftStartTimeTo) )) {
                            checkIns.add(punchDateTime);
                        } else if ((punchDateTime.after(breakStartTimeFrom) || punchDateTime.equals(breakStartTimeFrom)) && (punchDateTime.before(breakStartTimeTo) || punchDateTime.equals(breakStartTimeTo))){
                            breaks.add(punchDateTime);
                        }else if ((punchDateTime.after(shiftEndTimeFrom) || punchDateTime.equals(shiftEndTimeFrom)) && (punchDateTime.before(shiftEndTimeTo) || punchDateTime.equals(shiftEndTimeTo))){
                            checkOuts.add(punchDateTime);
                        }else {
                            noOfRejectedPunches = noOfRejectedPunches+1;
                        }
                        empWorkHours.setEmpId(punchDetails.enrollId());
                        //empWorkHours.setIsManual(false);
                        empWorkHours.setTimeType("");
                        if(checkIns.size() >0 ) {
                            empWorkHours.setCheckInTime(checkIns.get(0));
                            noOfValidPunches = noOfValidPunches+1;
                        }
                        if (breaks.size() > 1) {
                            empWorkHours.setBreakOutTime(breaks.get(0));
                            if (breaks.size() >= 2) {
                                empWorkHours.setBreakInTime(breaks.get(breaks.size()-1));
                                noOfValidPunches = noOfValidPunches+2;
                            }else {
                                noOfValidPunches = noOfValidPunches+1;
                            }
                            if (empWorkHours.getBreakInTime() != null && empWorkHours.getBreakOutTime() != null) {
                                empWorkHours.setBreakHours((empWorkHours.getBreakInTime().getTime()-empWorkHours.getBreakOutTime().getTime())/3600000.0f);
                            }else {
                                empWorkHours.setBreakHours(0);
                            }
                        }else {
                            if (breaks.size() != 0) {
                                empWorkHours.setBreakOutTime(breaks.get(0));
                                noOfValidPunches = noOfValidPunches+1;
                            }
                        }

                        if (checkOuts.size() > 1) {
                            empWorkHours.setCheckOutTime(checkOuts.get(checkOuts.size()-1));
                            noOfValidPunches = noOfValidPunches+(checkOuts.size()-1);
                        }else {
                            if (checkOuts.size()!=0) {
                                empWorkHours.setCheckOutTime(checkOuts.get(0));
                                noOfValidPunches = noOfValidPunches+1;
                            }
                        }
                        int rejectedPunches = noOfRejectedPunches+(checkIns.size()+breaks.size()+checkOuts.size())-noOfValidPunches;
                        if (empWorkHours.getCheckOutTime() != null && empWorkHours.getCheckInTime() != null) {
                            if (noOfValidPunches >= minValidPunches) {
                                empWorkHours.setWorkHours((empWorkHours.getCheckOutTime().getTime()-empWorkHours.getCheckInTime().getTime())/3600000.0f);
                            }else {
                                empWorkHours.setWorkHours(0);
                            }
                        }else {
                            empWorkHours.setWorkHours(0);
                        }
                        empWorkHours.setNoOfValidPunches(noOfValidPunches);
                        empWorkHours.setNoOfRejectedPunches(rejectedPunches);
                        listOfWorkHoursDetails.add(empWorkHours);
                    }else {
                        //punchDateTime = formatter.parse(punchDetails.checkTime()+"");
                        punchDateTime = fullPunchDate;
                        if ((punchDateTime.after(shiftStartTimeFrom) || punchDateTime.equals(shiftStartTimeFrom)) && (punchDateTime.before(shiftStartTimeTo) || punchDateTime.equals(shiftStartTimeTo))) {
                            checkIns.add(punchDateTime);
                        } else if ((punchDateTime.after(breakStartTimeFrom) || punchDateTime.equals(breakStartTimeFrom)) && (punchDateTime.before(breakStartTimeTo) || punchDateTime.equals(breakStartTimeTo))){
                            breaks.add(punchDateTime);
                        }else if ((punchDateTime.after(shiftEndTimeFrom) || punchDateTime.equals(shiftEndTimeFrom)) && (punchDateTime.before(shiftEndTimeTo) || punchDateTime.equals(shiftEndTimeTo))){
                            checkOuts.add(punchDateTime);
                        }else {
                            noOfRejectedPunches = noOfRejectedPunches+1;
                        }
                    }
                }

                a++;
            }
            String key = entry.getKey();
            String[] keys = key.split("-");
            userid = keys[1];

        }

        return listOfWorkHoursDetails;
    }

    public Map <String,List<PunchRow>> getEmployeePunchDetailsMapByUseridSpecifiedTimes (Map <String,List<PunchRow>> mapofUsers,Map <Integer,PunchHandlingRule> punchHandlingRulesMap) {
        Map <String,List<PunchRow> > listPuchDetailsByDateMap = new LinkedHashMap<String, List<PunchRow>>();
        SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
        List<PunchRow> listPuchDetailsByDate = null;
        int mapKey = 0;
        for (Map.Entry<String,List<PunchRow>> entry:mapofUsers.entrySet())
        {
            List<PunchRow> listPuchDetails  = entry.getValue();
            Date checkInDate = null;
            int a =0;
            for(PunchRow punchDetails : listPuchDetails) {
                try {
                    if (a == 0) {
                        listPuchDetailsByDate = new ArrayList<PunchRow>();
                        listPuchDetailsByDate.add(punchDetails);
                        checkInDate = formatter.parse(punchDetails.checkTime()+"");
                        listPuchDetailsByDateMap.put(mapKey+"-"+punchDetails.id(), listPuchDetailsByDate);
                        a++;
                    }else {
                        if (formatter.parse(punchDetails.checkTime()+"").equals(checkInDate)) {
                            listPuchDetailsByDate.add(punchDetails);
                            a++;
                        }else {
                            a = 1;
                            mapKey++;
                            listPuchDetailsByDate = new ArrayList<PunchRow>();
                            listPuchDetailsByDate.add(punchDetails);
                            listPuchDetailsByDateMap.put(mapKey+"-"+punchDetails.id(), listPuchDetailsByDate);
                            checkInDate = formatter.parse(punchDetails.checkTime()+"");
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            mapKey++;
        }

        return listPuchDetailsByDateMap;

    }

    private Date toDateFromObject(Object checkTimeObj) {
        ZoneId zone = ZoneId.systemDefault();
        if (checkTimeObj == null) return null;

        // handle java.time.LocalDateTime
        if (checkTimeObj instanceof java.time.LocalDateTime ldt) {
            return Date.from(ldt.atZone(zone).toInstant());
        }

        // handle java.time.LocalDate
        if (checkTimeObj instanceof java.time.LocalDate ld) {
            return Date.from(ld.atStartOfDay(zone).toInstant());
        }

        // handle java.sql.Timestamp
        if (checkTimeObj instanceof java.sql.Timestamp ts) {
            return new Date(ts.getTime());
        }

        // try parsing ISO dates from string (e.g. "2026-01-20T08:00" or "2026-01-20T08:00:00")
        String s = checkTimeObj.toString();
        try {
            java.time.LocalDateTime ldt = java.time.LocalDateTime.parse(s, java.time.format.DateTimeFormatter.ISO_LOCAL_DATE_TIME);
            return Date.from(ldt.atZone(zone).toInstant());
        } catch (java.time.format.DateTimeParseException ignored) { }

        // fallback: try parsing with a forgiving formatter
        try {
            java.time.OffsetDateTime odt = java.time.OffsetDateTime.parse(s, java.time.format.DateTimeFormatter.ISO_OFFSET_DATE_TIME);
            return Date.from(odt.toInstant());
        } catch (java.time.format.DateTimeParseException ignored) { }

        // last fallback: try legacy SimpleDateFormat patterns used previously
        try {
            java.text.SimpleDateFormat fmt = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            return fmt.parse(s);
        } catch (Exception e) {
            return null;
        }
    }

    private Date truncateToDate(Date dt) {
        if (dt == null) return null;
        Calendar cal = Calendar.getInstance();
        cal.setTime(dt);
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        return cal.getTime();
    }

    public Map<String, Map<String, List<PunchRow>>> getCheckinCheckOutMap(
            RunJob runJob
    ) {

        // 1) Prepare emp list
        // List<String> empCards = parseEmpCards(runJobDTO, empIdsCsv);

        // 2) Prepare date range: [from, to+1day)
        // LocalDate from = LocalDate.parse(runJobDTO.getPunchDateFrom());
        //LocalDate to = LocalDate.parse(runJobDTO.getPunchDateTo()).plusDays(1);

        // LocalDateTime fromDt = from.atStartOfDay();
        // LocalDateTime toDt = to.atStartOfDay();

        // FIX: pass empId first and the other id/threshold second
        List<PunchRow> rows = punchQueryRepo.fetchPunchRows(runJob.id(),runJob.empId());

        Map<String, List<PunchRow>> shiftMap = new HashMap<>();
        Map<String, List<PunchRow>> specifiedMap = new HashMap<>();
        Map<String, List<PunchRow>> noMethodMap = new HashMap<>();

        for (PunchRow r : rows) {
            PunchRow pd = new PunchRow(
                    r.id(),
                    r.enrollId(),
                    r.checkTime(),          // change PunchRow field type to LocalDateTime ideally
                    r.checkType(),
                    r.sn(),
                    r.punchHandlingRuleId(),
                    r.timeCalculationMethod()
            );

            String method = normalizeMethod(r.timeCalculationMethod());

            if (SHIFT_DURATION.equals(method)) {
                shiftMap.computeIfAbsent(pd.enrollId(), k -> new ArrayList<>()).add(pd);
            } else if (SPECIFIED_TIMES.equals(method)) {
                specifiedMap.computeIfAbsent(pd.enrollId(), k -> new ArrayList<>()).add(pd);
            } else {
                noMethodMap.computeIfAbsent(pd.enrollId(), k -> new ArrayList<>()).add(pd);
            }
        }

        Map<String, Map<String, List<PunchRow>>> result = new HashMap<>();
        result.put(SHIFT_DURATION, shiftMap);
        result.put(SPECIFIED_TIMES, specifiedMap);
        result.put(WITHOUT_TIMECAL, noMethodMap);
        return result;
    }

    private static String normalizeMethod(String m) {
        if (m == null || m.isBlank()) return WITHOUT_TIMECAL;
        // keep it consistent with your DB values
        return m.trim();
    }


    public Map <Integer,PunchHandlingRule>  getEmployeePunchRulesMap(List<PunchHandlingRule> punchHandlingRulesempWorkHoursJobList) {

        Map <Integer,PunchHandlingRule> punchHandlingRulesMap = new HashMap<Integer, PunchHandlingRule>();

        for(PunchHandlingRule PunchHandlingRule : punchHandlingRulesempWorkHoursJobList)
        {
            punchHandlingRulesMap.put(PunchHandlingRule.getId(), PunchHandlingRule);
        }

        return punchHandlingRulesMap;
    }

    private void recomputeAndUpsert(DailyAttendanceId key) {
        String enrollId = key.getEnrollId();
        LocalDate date = key.getWorkDate();

        LocalDateTime start = date.atStartOfDay();
        LocalDateTime end = date.plusDays(1).atStartOfDay();

        List<CheckInOut> punches =
                checkInOutRepository.findByEnrollIdAndCheckTimeBetweenOrderByCheckTimeAsc(enrollId, start, end);

        LocalDateTime firstIn = null;
        LocalDateTime lastOut = null;

        long breakMinutes = 0;
        LocalDateTime openBreakStart = null;

        for (CheckInOut p : punches) {
            int type = p.getCheckType();
            LocalDateTime t = p.getCheckTime();

            if (IN == type) {
                if (firstIn == null || t.isBefore(firstIn)) firstIn = t;
            } else if (OUT== type) {
                if (lastOut == null || t.isAfter(lastOut)) lastOut = t;
            } else if (BREAK_IN == type) {
                // start a break only if one isn't already open
                if (openBreakStart == null) openBreakStart = t;
            } else if (BREAK_OUT== type) {
                // close break if there is an open one
                if (openBreakStart != null && !t.isBefore(openBreakStart)) {
                    breakMinutes += Duration.between(openBreakStart, t).toMinutes();
                    openBreakStart = null;
                }
            }
        }

        long grossMinutes = 0;
        long netMinutes = 0;

        if (firstIn != null && lastOut != null && !lastOut.isBefore(firstIn)) {
            grossMinutes = Duration.between(firstIn, lastOut).toMinutes();
            netMinutes = Math.max(0, grossMinutes - breakMinutes);
        } else {
            // no valid IN/OUT pair -> keep 0 mins
            breakMinutes = 0;
        }

        DailyAttendance daily = dailyAttendanceRepository.findById(key).orElseGet(() -> new DailyAttendance(key));
        daily.setFirstIn(firstIn);
        daily.setLastOut(lastOut);
        daily.setBreakMinutes((int) breakMinutes);
        daily.setGrossMinutes((int) grossMinutes);
        daily.setNetMinutes((int) netMinutes);
        daily.setLastUpdated(LocalDateTime.now());

        dailyAttendanceRepository.save(daily);
    }

    public static Date addHoursToDate(Date date,int hours,int minutes) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.HOUR_OF_DAY, hours);
        calendar.add(Calendar.MINUTE, minutes);
        return calendar.getTime();
    }

    public static Date setHoursToDate(Date date,int hours,int minutes) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.set(Calendar.HOUR_OF_DAY, hours);
        calendar.set(Calendar.MINUTE, minutes);
        return calendar.getTime();
    }

    private String normalize(String s) {
        return s == null ? "" : s.trim().toUpperCase(Locale.ROOT);
    }
}