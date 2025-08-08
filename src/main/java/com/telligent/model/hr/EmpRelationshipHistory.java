package com.telligent.model.hr;

import jakarta.persistence.*;
import lombok.Data;


@Entity
@Data
public class EmpRelationshipHistory extends EmpRelationshipBase{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no", nullable = false)
    private Integer seqNo;
}