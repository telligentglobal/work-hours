package com.telligent.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "organization")
@Inheritance(strategy = InheritanceType.JOINED)

public class Organization extends BaseAuditDTO{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no")
    private Integer seqNo;

    @Column(name = "emp_id", length = 45)
    private String empId;



    @Column(name = "org_level_1")
    private Integer orgLevel1;

    @Column(name = "org_level_2")
    private Integer orgLevel2;

    @Column(name = "org_level_3")
    private Integer orgLevel3;

    @Column(name = "org_level_4")
    private Integer orgLevel4;

    @Column(name = "supervisor", length = 45)
    private String supervisor;

    @Column(name = "team")
    private Integer team;

    @Column(name = "sub_team")
    private Integer subTeam;

    @Column(name = "comments", length = 150)
    private String comments;


}