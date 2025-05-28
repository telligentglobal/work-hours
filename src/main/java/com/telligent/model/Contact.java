package com.telligent.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "contact")
public class Contact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", nullable = false)
    private Integer seqNo;

    @Column(name = "emp_id", length = 255)
    private String empId;

    @Column(name = "effective_date")
    @Temporal(TemporalType.DATE)
    private Date effectiveDate;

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

    @Column(name = "created_by", length = 255)
    private String createdBy;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    @Column(name = "updated_by", length = 255)
    private String updatedBy;

    @Column(name = "updated_date")
    private LocalDateTime updatedDate;
}