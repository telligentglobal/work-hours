package com.telligent.model;

import jakarta.persistence.*;


@Entity (name = "compensation_history")
public class CompensationHistory extends CompensationBase{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", nullable = false)
    private Integer seqNo;
}