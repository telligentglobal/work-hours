package com.telligent.model.timesheet;

import jakarta.persistence.*;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.sql.Date;
import java.time.LocalDateTime;

@Entity
@Data
public class EmpAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer seqNo;
    private String empId;

    private Date effectiveDate;

    private String clockGroup;

    private String attendanceGroup;

    private String canSeeSelf;

    private LocalDateTime updatedDate;

    private String updatedBy;

    private String comments;

    private String attendanceExemptReason;

    private String timeCalculationGroup;

    @PrePersist
    protected void onCreate() {
        this.updatedDate = LocalDateTime.now();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth != null && auth.isAuthenticated()){
            this.updatedBy = auth.getName();
        }
        // set createdBy from security context or session
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedDate = LocalDateTime.now();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if(auth != null && auth.isAuthenticated()){
            this.updatedBy = auth.getName();
        }
        // set updatedBy from security context or session
    }
}
