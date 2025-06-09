package com.telligent.model.reference;

import com.telligent.model.BaseAuditDTO;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class City extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    private Integer stateId;
}