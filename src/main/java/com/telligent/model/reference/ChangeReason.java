package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

@Entity(name = "change_reason")
@Data
public class ChangeReason extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;


}