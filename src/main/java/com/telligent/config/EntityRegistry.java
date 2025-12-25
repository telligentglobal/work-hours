package com.telligent.config;

import com.telligent.model.*;
import com.telligent.model.hr.*;
import com.telligent.model.reference.*;
import com.telligent.model.timesheet.EmpAttendance;
import com.telligent.model.timesheet.EmpWorkHourDetails;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class EntityRegistry {

    private final Map<String, Class<?>> entityMap = new HashMap<>();

    @PostConstruct
    public void init() {
        entityMap.put("user", User.class);

        entityMap.put("person", Person.class);
        entityMap.put("person_history", PersonHistory.class);

        entityMap.put("contact", Contact.class);
        entityMap.put("contact_history", ContactHistory.class);

        entityMap.put("organization", Organization.class);
        entityMap.put("organization_history", OrganizationHistory.class);

        entityMap.put("compensation", Compensation.class);
        entityMap.put("compensation_history", CompensationHistory.class);

        entityMap.put("employment", Employment.class);
        entityMap.put("employment_history", EmploymentHistory.class);

        entityMap.put("emp_relationship", EmpRelationship.class);
        entityMap.put("emp_relationship_history", EmpRelationshipHistory.class);

        entityMap.put("emp_attendance", EmpAttendance.class);
        entityMap.put("emp_documents", EmpDocuments.class);

        entityMap.put("state", State.class);
        entityMap.put("city", City.class);

        entityMap.put("org1", Org1.class);
        entityMap.put("org2", Org2.class);
        entityMap.put("org3", Org3.class);
        entityMap.put("org4", Org4.class);

        entityMap.put("status", Status.class);
        entityMap.put("category", Category.class);
        entityMap.put("classification", Classification.class);
        entityMap.put("change_reason", ChangeReason.class);
        entityMap.put("documentType", DocumentType.class);
        entityMap.put("relationship", Relationship.class);
        entityMap.put("payGroup", PayGroup.class);
        entityMap.put("payCode", PayCode.class);
        entityMap.put("payEntity", PayEntity.class);
        entityMap.put("payStructure", PayStructure.class);

        entityMap.put("grade", Grade.class);
        entityMap.put("job", Job.class);
        entityMap.put("step", Step.class);
        entityMap.put("timeCode", TimeCode.class);
        entityMap.put("clocks", Clocks.class);
        entityMap.put("clockGroup", ClockGroup.class);
        entityMap.put("attendanceGroup", AttendanceGroup.class);
        entityMap.put("attendanceExemptReason", AttendanceExemptReason.class);
        entityMap.put("punchHandlingRules", PunchHandlingRules.class);
        entityMap.put("holidayCalendar", HolidayCalendar.class);
        entityMap.put("rateSource", RateSource.class);
        entityMap.put("rateType", RateType.class);

        entityMap.put("empWorkHourDetails", EmpWorkHourDetails.class);
    }

    public Class<?> getEntityClass(String name) {
        return entityMap.get(name);
    }

    public boolean isEntitySupported(String name) {
        return entityMap.containsKey(name);
    }
}

