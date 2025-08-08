package com.telligent.model.hr;

import jakarta.persistence.*;


@Entity (name = "contact_history")
public class ContactHistory extends ContactBase{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", nullable = false)
    private Integer seqNo;
}