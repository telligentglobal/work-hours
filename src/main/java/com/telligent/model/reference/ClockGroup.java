package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
public class ClockGroup extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    private String clockGroupId;
    private String clockLocation;
    private LocalDate startDate;
    private LocalDate endDate;
    private String clockIds;
    private String parentClockGroupId;
    private Boolean isParent;
    private Boolean isDummy;
}