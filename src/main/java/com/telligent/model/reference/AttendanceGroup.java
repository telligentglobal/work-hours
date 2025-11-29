package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalTime;

@Entity
@Data
public class AttendanceGroup extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String attendanceGroupName;
    private String dayDefinition;

    private LocalTime dayStart;
    private LocalTime dayEnd;

    private String dayLightSaving;
    private String defaultPayCode;

    private String roundBackward;
    private String roundForward;

    private String workDays;
    private String weekStart;

    private String shiftStart;
    private String shiftEnd;

    private String mustArriveBefore;
    private String mustNotLeaveBefore;

    private String holidayCalendar;
    private String payBy;

    private String minimum;
    private String round;

    private String splitCrossMidnightTime;

    private String dayToCredit;
    private LocalTime whenToSplit;

    private Float maximumHours;
}
