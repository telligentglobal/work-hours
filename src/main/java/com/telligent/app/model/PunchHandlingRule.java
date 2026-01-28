// java
package com.telligent.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "punch_handling_rules")
public class PunchHandlingRule {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String value;

    private String description;

    @Column(name = "time_calculation_name", unique = true)
    private String timeCalculationName;

    @Column(name = "time_calculation_method")
    private String timeCalculationMethod;

    @Column(name = "max_shift_hours")
    private Float maxShiftHours;

    @Column(name = "no_of_breaks_allowed")
    private Integer noOfBreaksAllowed;

    @Column(name = "min_hours_before_first_break")
    private Float minHoursBeforeFirstBreak;

    @Column(name = "deduct_first_break_hours")
    private String deductFirstBreakHours;

    @Column(name = "min_first_break_hours")
    private Float minFirstBreakHours;

    @Column(name = "min_hours_before_second_break")
    private Float minHoursBeforeSecondBreak;

    @Column(name = "deduct_second_break_hours")
    private String deductSecondBreakHours;

    @Column(name = "min_second_break_hours")
    private Float minSecondBreakHours;

    @Column(name = "min_hour_before_shift_end")
    private Float minHourBeforeShiftEnd;

    @Column(name = "must_arrive_before")
    private String mustArriveBefore;

    @Column(name = "must_not_leave_before")
    private String mustNotLeaveBefore;

    @Column(name = "apply_late_early_rule")
    private Boolean applyLateEarlyRule;

    @Column(name = "shift_start_time_range_from")
    private String shiftStartTimeRangeFrom;

    @Column(name = "shift_start_time_range_to")
    private String shiftStartTimeRangeTo;

    @Column(name = "break_start_time_range_from")
    private String breakStartTimeRangeFrom;

    @Column(name = "break_start_time_range_to")
    private String breakStartTimeRangeTo;

    @Column(name = "shift_end_time_range_from")
    private String shiftEndTimeRangeFrom;

    @Column(name = "shift_end_time_range_to")
    private String shiftEndTimeRangeTo;

    @Column(name = "min_no_of_valid_punches")
    private Integer minNoOfValidPunches;

    @Column(name = "is_active")
    private Boolean isActive;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Column(name = "updated_by")
    private String updatedBy;

    public PunchHandlingRule() {}

    // getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getValue() { return value; }
    public void setValue(String value) { this.value = value; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getTimeCalculationName() { return timeCalculationName; }
    public void setTimeCalculationName(String timeCalculationName) { this.timeCalculationName = timeCalculationName; }

    public String getTimeCalculationMethod() { return timeCalculationMethod; }
    public void setTimeCalculationMethod(String timeCalculationMethod) { this.timeCalculationMethod = timeCalculationMethod; }

    public Float getMaxShiftHours() { return maxShiftHours; }
    public void setMaxShiftHours(Float maxShiftHours) { this.maxShiftHours = maxShiftHours; }

    public Integer getNoOfBreaksAllowed() { return noOfBreaksAllowed; }
    public void setNoOfBreaksAllowed(Integer noOfBreaksAllowed) { this.noOfBreaksAllowed = noOfBreaksAllowed; }

    public Float getMinHoursBeforeFirstBreak() { return minHoursBeforeFirstBreak; }
    public void setMinHoursBeforeFirstBreak(Float minHoursBeforeFirstBreak) { this.minHoursBeforeFirstBreak = minHoursBeforeFirstBreak; }

    public String getDeductFirstBreakHours() { return deductFirstBreakHours; }
    public void setDeductFirstBreakHours(String deductFirstBreakHours) { this.deductFirstBreakHours = deductFirstBreakHours; }

    public Float getMinFirstBreakHours() { return minFirstBreakHours; }
    public void setMinFirstBreakHours(Float minFirstBreakHours) { this.minFirstBreakHours = minFirstBreakHours; }

    public Float getMinHoursBeforeSecondBreak() { return minHoursBeforeSecondBreak; }
    public void setMinHoursBeforeSecondBreak(Float minHoursBeforeSecondBreak) { this.minHoursBeforeSecondBreak = minHoursBeforeSecondBreak; }

    public String getDeductSecondBreakHours() { return deductSecondBreakHours; }
    public void setDeductSecondBreakHours(String deductSecondBreakHours) { this.deductSecondBreakHours = deductSecondBreakHours; }

    public Float getMinSecondBreakHours() { return minSecondBreakHours; }
    public void setMinSecondBreakHours(Float minSecondBreakHours) { this.minSecondBreakHours = minSecondBreakHours; }

    public Float getMinHourBeforeShiftEnd() { return minHourBeforeShiftEnd; }
    public void setMinHourBeforeShiftEnd(Float minHourBeforeShiftEnd) { this.minHourBeforeShiftEnd = minHourBeforeShiftEnd; }

    public String getMustArriveBefore() { return mustArriveBefore; }
    public void setMustArriveBefore(String mustArriveBefore) { this.mustArriveBefore = mustArriveBefore; }

    public String getMustNotLeaveBefore() { return mustNotLeaveBefore; }
    public void setMustNotLeaveBefore(String mustNotLeaveBefore) { this.mustNotLeaveBefore = mustNotLeaveBefore; }

    public Boolean getApplyLateEarlyRule() { return applyLateEarlyRule; }
    public void setApplyLateEarlyRule(Boolean applyLateEarlyRule) { this.applyLateEarlyRule = applyLateEarlyRule; }

    public String getShiftStartTimeRangeFrom() { return shiftStartTimeRangeFrom; }
    public void setShiftStartTimeRangeFrom(String shiftStartTimeRangeFrom) { this.shiftStartTimeRangeFrom = shiftStartTimeRangeFrom; }

    public String getShiftStartTimeRangeTo() { return shiftStartTimeRangeTo; }
    public void setShiftStartTimeRangeTo(String shiftStartTimeRangeTo) { this.shiftStartTimeRangeTo = shiftStartTimeRangeTo; }

    public String getBreakStartTimeRangeFrom() { return breakStartTimeRangeFrom; }
    public void setBreakStartTimeRangeFrom(String breakStartTimeRangeFrom) { this.breakStartTimeRangeFrom = breakStartTimeRangeFrom; }

    public String getBreakStartTimeRangeTo() { return breakStartTimeRangeTo; }
    public void setBreakStartTimeRangeTo(String breakStartTimeRangeTo) { this.breakStartTimeRangeTo = breakStartTimeRangeTo; }

    public String getShiftEndTimeRangeFrom() { return shiftEndTimeRangeFrom; }
    public void setShiftEndTimeRangeFrom(String shiftEndTimeRangeFrom) { this.shiftEndTimeRangeFrom = shiftEndTimeRangeFrom; }

    public String getShiftEndTimeRangeTo() { return shiftEndTimeRangeTo; }
    public void setShiftEndTimeRangeTo(String shiftEndTimeRangeTo) { this.shiftEndTimeRangeTo = shiftEndTimeRangeTo; }

    public Integer getMinNoOfValidPunches() { return minNoOfValidPunches; }
    public void setMinNoOfValidPunches(Integer minNoOfValidPunches) { this.minNoOfValidPunches = minNoOfValidPunches; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public LocalDateTime getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(LocalDateTime updatedDate) { this.updatedDate = updatedDate; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }
}