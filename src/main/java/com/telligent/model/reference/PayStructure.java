package com.telligent.model.reference;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class PayStructure extends RefBaseDTO {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    private String payStructureName;
    private String description;
    private int jobCode;
    private int gradeLevel;
    private int step;
    private String employeeType;
    private float minBasePay;
    private float midPointPay;
    private float maxBasePay;
    private String defaultBasePay;
    @Column(name = "allowance_1")
    private float allowance1;
    @Column(name = "allowance_2")
    private float allowance2;
    @Column(name = "allowance_3")
    private float allowance3;
    @Column(name = "allowance_4")
    private float allowance4;
    @Column(name = "allowance_5")
    private float allowance5;
    @Column(name = "allowance_6")
    private float allowance6;
    @Column(name = "allowance_7")
    private float allowance7;
    @Column(name = "allowance_8")
    private float allowance8;
    @Column(name = "allowance_9")
    private float allowance9;
    @Column(name = "allowance_10")
    private float allowance10;
    @Column(name = "allowance_11")
    private float allowance11;
    @Column(name = "allowance_12")
    private float allowance12;
    private float grossPay;
}