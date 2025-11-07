package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Data
public class ClockGroup extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    private String clock_group_id;
    private String clock_location;
    private LocalDateTime startDate;
    private LocalDateTime endDate;
    private String clockIds;
    private String parentClockGroupId;
    private Boolean isParent;
    private Boolean isDummy;
}