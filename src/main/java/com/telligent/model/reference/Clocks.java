package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class Clocks extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    private String clockId;
    private String alias;
    private LocalDate startDate;
    private LocalDate endDate;
}