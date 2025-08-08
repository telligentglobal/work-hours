package com.telligent.model.hr;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
public class Contact extends ContactBase{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", nullable = false)
    private Integer seqNo;

}