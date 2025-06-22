package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PayGroup extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;


}