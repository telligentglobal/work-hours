package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Classification extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;


}