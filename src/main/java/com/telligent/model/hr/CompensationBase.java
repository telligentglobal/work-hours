package com.telligent.model.hr;

import com.telligent.model.BaseAuditDTO;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@MappedSuperclass
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompensationBase extends BaseAuditDTO {

    @Column(name = "emp_id", length = 255, unique = true)
    private String empId;

    @Column(name = "pay_entity")
    private String payEntity;

    @Column(name = "pay_group")
    private String payGroup;

    @Column(name = "pay_structure")
    private String payStructure;

    @Column(name = "pay_type")
    private String payType;

    @Column(name = "basic_pay", precision = 19, scale = 4)
    private BigDecimal basicPay;

    @Column(name = "allowances", precision = 19, scale = 4)
    private BigDecimal allowances;

    @Column(name = "comments")
    private String comments;

    private String override;

}