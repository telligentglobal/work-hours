package com.telligent.app.model;

import java.util.Date;




public class EmpOverTimeWorkHoursDetails {

    private String  empId;
    private Date punchDate;
    private Date ACTUAL_Start_TIME;
    private Date ACTUAL_End_TIME;
    private float workHours;
    private String overtimeSet;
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
     * @return the aCTUAL_Start_TIME
     */
    public Date getACTUAL_Start_TIME() {
        return ACTUAL_Start_TIME;
    }
    /**
     * @param aCTUAL_Start_TIME the aCTUAL_Start_TIME to set
     */
    public void setACTUAL_Start_TIME(Date aCTUAL_Start_TIME) {
        ACTUAL_Start_TIME = aCTUAL_Start_TIME;
    }
    /**
     * @return the aCTUAL_End_TIME
     */
    public Date getACTUAL_End_TIME() {
        return ACTUAL_End_TIME;
    }
    /**
     * @param aCTUAL_End_TIME the aCTUAL_End_TIME to set
     */
    public void setACTUAL_End_TIME(Date aCTUAL_End_TIME) {
        ACTUAL_End_TIME = aCTUAL_End_TIME;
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
