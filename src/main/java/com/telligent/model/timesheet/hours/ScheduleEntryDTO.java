package com.telligent.model.timesheet.hours;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;

@Entity(name = "emp_schedule_entry_details")
@Data

public class ScheduleEntryDTO {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private int id;
    private String empId;
    private String JobName;
    private String punchDate;
    private String payCode;
    private String breakHours;
    private String workHours;
    private String checkInTime;
    private String breakOut;
    private String breakIn;
    private String checkOutTime;
    private String orgLevel1;
    private String orgLevel2;
    private String orgLevel3;
    private String orgLevel4;
    private String team;

    private LocalDateTime jobRunDate;
    private String runBy;

    @PrePersist
    protected void onCreate() {
        this.jobRunDate = LocalDateTime.now();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth != null && auth.isAuthenticated()){
            this.runBy = auth.getName();
        }
    }

}