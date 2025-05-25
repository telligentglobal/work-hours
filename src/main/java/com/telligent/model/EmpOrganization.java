package com.telligent.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity(name = "emp_organization")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpOrganization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer seqNo;

    private String empId;

    private LocalDateTime effectiveDate;

    @Column(name = "org_level_1")
    private Integer orgLevel1;

    @Column(name = "org_level_2")
    private Integer orgLevel2;

    @Column(name = "org_level_3")
    private Integer orgLevel3;

    @Column(name = "org_level_4")
    private Integer orgLevel4;

    private String supervisor;

    private Integer team;

    private Integer subTeam;

    private String comments;

    private LocalDateTime updatedData;

    private String updatedBy;
}