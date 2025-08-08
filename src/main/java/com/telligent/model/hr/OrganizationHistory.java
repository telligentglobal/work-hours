package com.telligent.model.hr;

import jakarta.persistence.*;

@Entity (name = "organization_history")
public class OrganizationHistory extends OrganizationBase{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no")
    private Integer seqNo;
}