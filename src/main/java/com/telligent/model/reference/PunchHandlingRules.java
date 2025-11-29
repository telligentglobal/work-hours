package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PunchHandlingRules extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String timeCalculationName;
    private String timeCalculationMethod;

    private Float maxShiftHours;
    private Integer noOfBreaksAllowed;

    private Float minHoursBeforeFirstBreak;
    private String deductFirstBreakHours;
    private Float minFirstBreakHours;

    private Float minHoursBeforeSecondBreak;
    private String deductSecondBreakHours;
    private Float minSecondBreakHours;

    private Float minHourBeforeShiftEnd;

    private String mustArriveBefore;
    private String mustNotLeaveBefore;

    private Boolean applyLateEarlyRule;

    private String shiftStartTimeRangeFrom;
    private String shiftStartTimeRangeTo;

    private String breakStartTimeRangeFrom;
    private String breakStartTimeRangeTo;

    private String shiftEndTimeRangeFrom;
    private String shiftEndTimeRangeTo;

    private Integer minNoOfValidPunches;
}
