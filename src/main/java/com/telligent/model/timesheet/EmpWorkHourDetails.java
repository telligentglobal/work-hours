package com.telligent.model.timesheet;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
public class EmpWorkHourDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String jobName;

    private Date jobRunDate;

    private String runBy;

    private String empId;

    private Date punchDate;

    private Date checkInTime;

    private Date breakOut;

    private Date breakIn;

    private Float breakHours;

    private Date checkOutTime;

    private Integer noOfValidPunches;

    private Integer noOfRejectPunches;

    private Float workHours;

    private String comments;

    private String status;

    private Integer shiftNo;

    private String timeType;

    private Integer isManual;

}
