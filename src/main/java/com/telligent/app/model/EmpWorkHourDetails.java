// java
package com.telligent.app.model;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(
        name = "emp_work_hour_details",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"emp_id", "punch_date"})
        }
)
public class EmpWorkHourDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "JOB_NAME")
    private String jobName;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "JOB_RUN_DATE")
    private Date jobRunDate;

    @Column(name = "RUN_BY")
    private String runBy;

    @Column(name = "EMP_ID")
    private String empId;

    @Temporal(TemporalType.DATE)
    @Column(name = "PUNCH_DATE")
    private Date punchDate;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CHECK_IN_TIME")
    private Date checkInTime;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "BREAK_OUT")
    private Date breakOut;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "BREAK_IN")
    private Date breakIn;

    @Column(name = "BREAK_HOURS")
    private Float breakHours;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "CHECK_OUT_TIME")
    private Date checkOutTime;

    @Column(name = "NO_OF_VALID_PUNCHES")
    private Integer noOfValidPunches;

    @Column(name = "NO_OF_REJECT_PUNCHES")
    private Integer noOfRejectedPunches;

    @Column(name = "WORK_HOURS")
    private Float workHours;

    @Column(name = "COMMENTS")
    private String comments;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "shift_no")
    private Integer shiftNo;

    @Column(name = "timeType")
    private String timeType;

    @Column(name = "isManual")
    private Integer isManual;

    public EmpWorkHourDetails() {}

    // getters & setters (only essential ones shown for brevity)

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getJobName() { return jobName; }
    public void setJobName(String jobName) { this.jobName = jobName; }

    public Date getJobRunDate() { return jobRunDate; }
    public void setJobRunDate(Date jobRunDate) { this.jobRunDate = jobRunDate; }

    public String getRunBy() { return runBy; }
    public void setRunBy(String runBy) { this.runBy = runBy; }

    public String getEmpId() { return empId; }
    public void setEmpId(String empId) { this.empId = empId; }

    public Date getPunchDate() { return punchDate; }
    public void setPunchDate(Date punchDate) { this.punchDate = punchDate; }

    public Date getCheckInTime() { return checkInTime; }
    public void setCheckInTime(Date checkInTime) { this.checkInTime = checkInTime; }

    public Date getBreakOut() { return breakOut; }
    public void setBreakOut(Date breakOut) { this.breakOut = breakOut; }

    public Date getBreakIn() { return breakIn; }
    public void setBreakIn(Date breakIn) { this.breakIn = breakIn; }

    public Float getBreakHours() { return breakHours; }
    public void setBreakHours(Float breakHours) { this.breakHours = breakHours; }

    public Date getCheckOutTime() { return checkOutTime; }
    public void setCheckOutTime(Date checkOutTime) { this.checkOutTime = checkOutTime; }

    public Integer getNoOfValidPunches() { return noOfValidPunches; }
    public void setNoOfValidPunches(Integer noOfValidPunches) { this.noOfValidPunches = noOfValidPunches; }

    public Integer getNoOfRejectedPunches() { return noOfRejectedPunches; }
    public void setNoOfRejectedPunches(Integer noOfRejectedPunches) { this.noOfRejectedPunches = noOfRejectedPunches; }

    public Float getWorkHours() { return workHours; }
    public void setWorkHours(Float workHours) { this.workHours = workHours; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public Integer getShiftNo() { return shiftNo; }
    public void setShiftNo(Integer shiftNo) { this.shiftNo = shiftNo; }

    public String getTimeType() { return timeType; }
    public void setTimeType(String timeType) { this.timeType = timeType; }

    public Integer getIsManual() { return isManual; }
    public void setIsManual(Integer isManual) { this.isManual = isManual; }
}