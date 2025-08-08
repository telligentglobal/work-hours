package com.telligent.model.hr;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Organization extends OrganizationBase{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "seq_no")
    private Integer seqNo;

}