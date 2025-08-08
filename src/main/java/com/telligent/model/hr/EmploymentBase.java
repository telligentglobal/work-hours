package com.telligent.model.hr;

import com.telligent.model.BaseAuditDTO;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@MappedSuperclass
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmploymentBase extends BaseAuditDTO {

    @Column(name = "emp_id", length = 255, unique = true)
    private String empId;

    @Column(name = "status_id")
    private int statusId;

    @Column(name = "change_reason_id")
    private int changeReasonId;

    @Column(name = "classification_id")
    private int classificationId;

    @Column(name = "category_id")
    private int categoryId;

    @Column(name = "hire_date")
    private Date hireDate;

    @Column(name = "termination_date")
    private Date terminationDate;

    @Column(name = "projected_retirement_date")
    private Date projectedRetirementDate;

    @Column(name = "actual_retirement_date")
    private Date actualRetirementDate;

    @Column(name = "comments")
    private String comments;
}