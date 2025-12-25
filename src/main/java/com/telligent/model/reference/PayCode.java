package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Data
public class PayCode extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    private String payCode;
    private LocalDate startEffectiveDate;
    private LocalDate endEffectiveDate;
    private String taxable;
    private String overTimeEligible;

    private Integer rateType;
    private Integer rateSource;

    private BigDecimal rateAmount;

    @Column(name = "is_manual_entry_paycode")
    private Boolean manualEntryPaycode;

    @Column(name = "is_schedule_entry_paycode")
    private Boolean scheduleEntryPaycode;

}