package com.telligent.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity (name = "organization_history")
public class OrganizationHistory extends OrganizationBase{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no")
    private Integer seqNo;
}