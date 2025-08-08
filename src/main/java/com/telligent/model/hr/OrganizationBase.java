package com.telligent.model.hr;

import com.telligent.model.BaseAuditDTO;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@MappedSuperclass
@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationBase extends BaseAuditDTO {

    @Column(name = "emp_id", length = 45, unique = true)
    private String empId;

    @Column(name = "org_level_1")
    private Integer orgLevel1;

    @Column(name = "org_level_2")
    private Integer orgLevel2;

    @Column(name = "org_level_3")
    private Integer orgLevel3;

    @Column(name = "org_level_4")
    private Integer orgLevel4;

    @Column(name = "supervisor", length = 45)
    private String supervisor;

    @Column(name = "team")
    private Integer team;

    @Column(name = "sub_team")
    private Integer subTeam;

    @Column(name = "comments", length = 150)
    private String comments;

}