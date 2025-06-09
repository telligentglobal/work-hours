package com.telligent.model.reference;


import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.sql.Date;
import java.time.LocalDateTime;

@MappedSuperclass
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefBaseDTO {

    private String value;
    private String description;

    @Column(name = "is_active")
    private Boolean active;

    private LocalDateTime updatedDate;
    private String updatedBy;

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
