package com.telligent.model.hr;

import com.telligent.model.BaseAuditDTO;
import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@MappedSuperclass
@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmpRelationshipBase extends BaseAuditDTO {

    @Column(name = "emp_id", length = 255, unique = true)
    private String empId;

    @Column(name = "relative_1")
    private int relative1;
    @Column(name = "relationship_1")
    private int relationship1;

    @Column(name = "relative_2")
    private int relative2;
    @Column(name = "relationship_2")
    private int relationship2;

    @Column(name = "relative_3")
    private int relative3;
    @Column(name = "relationship_3")
    private int relationship3;

    @Column(name = "relative_4")
    private int relative4;
    @Column(name = "relationship_4")
    private int relationship4;

    @Column(name = "relative_5")
    private int relative5;
    @Column(name = "relationship_5")
    private int relationship5;

}