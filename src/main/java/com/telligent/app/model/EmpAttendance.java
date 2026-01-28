package com.telligent.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "emp_attendance")
public class EmpAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no")
    private Integer seqNo;

    @Column(name = "emp_id", nullable = false)
    private String empId;

    @Column(name = "effective_date")
    private LocalDateTime effectiveDate;

    @Column(name = "clock_group")
    private Integer clockGroup;

    @Column(name = "attendance_group")
    private Integer attendanceGroup;

    @Column(name = "can_see_self")
    private String canSeeSelf;

    @Column(name = "attendance_exempt_reason")
    private Integer attendanceExemptReason;

    @Column(name = "time_calculation_group")
    private Integer timeCalculationGroup;

    @Column(name = "comments", length = 150)
    private String comments;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;

    @Column(name = "updated_by")
    private String updatedBy;

    public EmpAttendance() {}

    public Integer getSeqNo() { return seqNo; }
    public void setSeqNo(Integer seqNo) { this.seqNo = seqNo; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }

    public Integer getClockGroup() { return clockGroup; }
    public void setClockGroup(Integer clockGroup) { this.clockGroup = clockGroup; }

    public Integer getAttendanceGroup() { return attendanceGroup; }
    public void setAttendanceGroup(Integer attendanceGroup) { this.attendanceGroup = attendanceGroup; }

    public String getCanSeeSelf() { return canSeeSelf; }
    public void setCanSeeSelf(String canSeeSelf) { this.canSeeSelf = canSeeSelf; }

    public Integer getAttendanceExemptReason() { return attendanceExemptReason; }
    public void setAttendanceExemptReason(Integer attendanceExemptReason) { this.attendanceExemptReason = attendanceExemptReason; }

    public Integer getTimeCalculationGroup() { return timeCalculationGroup; }
    public void setTimeCalculationGroup(Integer timeCalculationGroup) { this.timeCalculationGroup = timeCalculationGroup; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public LocalDateTime getUpdatedDate() { return updatedDate; }
    public void setUpdatedDate(LocalDateTime updatedDate) { this.updatedDate = updatedDate; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }
}