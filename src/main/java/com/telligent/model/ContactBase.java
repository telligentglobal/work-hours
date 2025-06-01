package com.telligent.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@MappedSuperclass
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContactBase extends BaseAuditDTO{

    @Column(name = "emp_id", length = 255, unique = true)
    private String empId;

    @Column(name = "address_line1", length = 65)
    private String addressLine1;

    @Column(name = "address_line2", length = 65)
    private String addressLine2;

    @Column(name = "city", length = 65)
    private String city;

    @Column(name = "state", length = 65)
    private String state;

    @Column(name = "zip", length = 65)
    private String zip;

    @Column(name = "work_phone", length = 65)
    private String workPhone;

    @Column(name = "work_mobile_phone", length = 65)
    private String workMobilePhone;

    @Column(name = "email", length = 65)
    private String email;

    @Column(name = "comments", length = 150)
    private String comments;

}