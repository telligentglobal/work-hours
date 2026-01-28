package com.telligent.app.dto;

import java.util.Date;




public class EmpWorkHours {


    private Integer id;

    private String  empId;
    private Date punchDate;
    private Date checkInTime;
    private Date breakOutTime;
    private Date breakInTime;
    private float breakHours;
    private Date checkOutTime;
    private Integer noOfValidPunches;
    private Integer noOfRejectedPunches;
    private float workHours;
    private String  comments;
    private Integer shiftNo;
    private String overtimeSet;
    private Integer isManual;
    private String timeType;




    /**
     * @return the timeType
     */
    public String getTimeType() {
        return timeType;
    }

    /**
     * @param timeType the timeType to set
     */
    public void setTimeType(String timeType) {
        this.timeType = timeType;
    }

    /**
     * @return the isManual
     */
    public Integer getIsManual() {
        return isManual;
    }

    /**
     * @param isManual the isManual to set
     */
    public void setIsManual(Integer isManual) {
        this.isManual = isManual;
    }

    /**
     * @return the shiftNo
     */
    public Integer getShiftNo() {
        return shiftNo;
    }

    /**
     * @param shiftNo the shiftNo to set
     */
    public void setShiftNo(Integer shiftNo) {
        this.shiftNo = shiftNo;
    }

    /**
     * @return the empId
     */
    public String getEmpId() {
        return empId;
    }

    /**
     * @param empId the empId to set
     */
    public void setEmpId(String empId) {
        this.empId = empId;
    }

    /**
     * @return the punchDate
     */
    public Date getPunchDate() {
        return punchDate;
    }

    /**
     * @param punchDate the punchDate to set
     */
    public void setPunchDate(Date punchDate) {
        this.punchDate = punchDate;
    }

    /**
     * @return the checkInTime
     */
    public Date getCheckInTime() {
        return checkInTime;
    }

    /**
     * @param checkInTime the checkInTime to set
     */
    public void setCheckInTime(Date checkInTime) {
        this.checkInTime = checkInTime;
    }



    /**
     * @return the checOutTime
     */
    public Date getCheckOutTime() {
        return checkOutTime;
    }

    /**
     * @param checOutTime the checOutTime to set
     */
    public void setCheckOutTime(Date checOutTime) {
        this.checkOutTime = checOutTime;
    }

    /**
     * @return the noOfValidPunches
     */
    public Integer getNoOfValidPunches() {
        return noOfValidPunches;
    }

    /**
     * @param noOfValidPunches the noOfValidPunches to set
     */
    public void setNoOfValidPunches(Integer noOfValidPunches) {
        this.noOfValidPunches = noOfValidPunches;
    }

    /**
     * @return the noOfRejectedPunches
     */
    public Integer getNoOfRejectedPunches() {
        return noOfRejectedPunches;
    }

    /**
     * @param noOfRejectedPunches the noOfRejectedPunches to set
     */
    public void setNoOfRejectedPunches(Integer noOfRejectedPunches) {
        this.noOfRejectedPunches = noOfRejectedPunches;
    }

    /**
     * @return the workHours
     */
    public float getWorkHours() {
        return workHours;
    }

    /**
     * @param workHours the workHours to set
     */
    public void setWorkHours(float workHours) {
        this.workHours = workHours;
    }

    /**
     * @return the comments
     */
    public String getComments() {
        return comments;
    }

    /**
     * @param comments the comments to set
     */
    public void setComments(String comments) {
        this.comments = comments;
    }

    @Override
    public String toString() {
        return "EmpWorkHoursDetails [empId=" + empId + ", punchDate=" + punchDate + ", checkInTime=" + checkInTime
                + ", checOutTime=" + checkOutTime + ", noOfValidPunches=" + noOfValidPunches + ", noOfRejectedPunches="
                + noOfRejectedPunches + ", workHours=" + workHours + ", comments=" + comments + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Date getBreakOutTime() {
        return breakOutTime;
    }

    public void setBreakOutTime(Date breakOutTime) {
        this.breakOutTime = breakOutTime;
    }

    public Date getBreakInTime() {
        return breakInTime;
    }

    public void setBreakInTime(Date breakInTime) {
        this.breakInTime = breakInTime;
    }

    public float getBreakHours() {
        return breakHours;
    }

    public void setBreakHours(float breakHours) {
        this.breakHours = breakHours;
    }

    /**
     * @return the overtimeSet
     */
    public String getOvertimeSet() {
        return overtimeSet;
    }

    /**
     * @param overtimeSet the overtimeSet to set
     */
    public void setOvertimeSet(String overtimeSet) {
        this.overtimeSet = overtimeSet;
    }




}
