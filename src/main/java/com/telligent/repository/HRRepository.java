package com.telligent.repository;

import com.telligent.model.DummyEntity;
import com.telligent.model.hr.EmpDocuments;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface HRRepository extends JpaRepository<DummyEntity, Long> {

    @Query(value = "select emp_id as empId,concat(emp_id, ' - ', first_name,' ', middle_name, ' ' ,last_name) as fullNameWithEmpId from person;", nativeQuery = true)
    List<Map<String,String>> getEmployees();

    @Query(value = "SELECT p.seq_no seqNo, p.emp_id empId,concat(first_name,' ', middle_name, ' ' ,last_name) as fullName,p.picture picture, IFNULL(NULLIF(org_data.org, ''), 'To be updated') AS org, IFNULL(NULLIF(org_data.team, ''), 'To be updated') AS team\n" +
            "FROM person p\n" +
            "LEFT JOIN (\n" +
            "  SELECT o.emp_id,CONCAT_WS(', ', org1.value, org2.value, org3.value, org4.value) AS org,team.team_name AS team\n" +
            "  FROM organization o\n" +
            "  LEFT JOIN org1 ON org1.id = o.org_level_1\n" +
            "  LEFT JOIN org2 ON org2.id = o.org_level_2\n" +
            "  LEFT JOIN org3 ON org3.id = o.org_level_3\n" +
            "  LEFT JOIN org4 ON org4.id = o.org_level_4\n" +
            "  LEFT JOIN team ON team.team_id = o.team\n" +
            "  WHERE o.emp_id = :empId\n" +
            ") AS org_data ON p.emp_id = org_data.emp_id\n" +
            "WHERE p.emp_id = :empId",nativeQuery = true)
    List<Map<String,String>> getDisplayPersonData(@Param("empId") String empId);

    @Query(value = "select seq_no seqNo, effective_date effectiveDate, address_line1 addressLine1, address_line2 addressLine2, zip, work_phone workPhone,work_mobile_phone workMobilePhone, email, comments,city,state from contact contact\n" +
            "where emp_id=:empId order by effective_date desc", nativeQuery = true)
    List<Map<String,String>> getContactData(@Param("empId") String empId);

    @Query(value = "select seq_no seqNo, effective_date effectiveDate, address_line1 addressLine1, address_line2 addressLine2, zip, work_phone workPhone,work_mobile_phone workMobilePhone, email, comments,c.id city,s.id state,c.value cityVal,s.value stateVal from contact_history contact_history \n" +
            "left join city c on c.id=contact_history.city \n" +
            "left join state s on s.id=contact_history.state where emp_id=:empId order by effective_date desc", nativeQuery = true)
    List<Map<String,String>> getContactHistoryData(@Param("empId") String empId);

    @Query(value = "select oh.seq_no seqNo,DATE(oh.effective_date) effectiveDate,org_level_1 orgLevel1,org1.value org1Value,org_level_2 orgLevel2,org2.value org2Value,org_level_3 orgLevel3,org3.value org3Value,org_level_4 orgLevel4,org4.value org4Value, \n" +
            "supervisor,concat(person.emp_id, ' - ', first_name,' ', middle_name, ' ' ,last_name) as fullNameWithEmpId,team,team.team_name teamName,sub_team subTeam,sub.team_name subTeamName,comments from organization_history oh \n" +
            "left join org1 on org1.id=org_level_1 \n" +
            "left join org2 on org2.id=org_level_2 \n" +
            "left join org3 on org3.id=org_level_3 \n" +
            "left join org4 on org4.id=org_level_4 \n" +
            "left join person on person.emp_id=supervisor \n" +
            "left join team on team.team_id=team \n" +
            "left join team sub on sub.team_id=sub_team \n" +
            "where oh.emp_id=:empId order by oh.effective_date desc", nativeQuery = true)
    List<Map<String,String>> getOrganizationHistoryData(@Param("empId") String empId);

    @Query(value = "select eh.seq_no seqNo,eh.actual_retirement_date actualRetirementDate,eh.category_id categoryId,eh.change_reason_id changeReasonId,eh.classification_id classificationId,eh.comments,\n" +
            "eh.effective_date effectiveDate,eh.emp_id empId,eh.hire_date hireDate,eh.projected_retirement_date projectedRetirementDate,eh.status_id statusId,eh.termination_date terminationDate,\n" +
            "s.value status,\n" +
            "ca.value category,\n" +
            "cl.value classification,\n" +
            "cr.value changeReason\n" +
            "from employment_history eh \n" +
            "left join status s on eh.status_id = s.id\n" +
            "left join category ca on eh.category_id = ca.id\n" +
            "left join classification cl on eh.classification_id = cl.id\n" +
            "left join change_reason cr on eh.status_id = cr.id\n" +
            "where eh.emp_id=:empId order by eh.effective_date desc", nativeQuery = true)
    List<Map<String,String>> getEmploymentHistoryData(@Param("empId") String empId);

    @Query(value = "select er.seq_no seqNo, er.emp_id empId,er.effective_date effectiveDate,\n" +
            "er.relative_1 relative1,er.relationship_1 relationship1,er.relative_2 relative2,er.relationship_2 relationship2,er.relative_3 relative3,\n" +
            "er.relationship_3 relationship3,er.relative_4 relative4,er.relationship_4 relationship4,er.relative_5 relative5,er.relationship_5 relationship5,\n" +
            "r1.value relationshipValue1,r2.value relationshipValue2,r3.value relationshipValue3,r4.value relationshipValue4,r5.value relationshipValue5,\n" +
            "concat(p1.emp_id, ' - ', p1.first_name,' ', p1.middle_name, ' ' ,p1.last_name) as fullNameWithEmpId1,\n" +
            "concat(p2.emp_id, ' - ', p2.first_name,' ', p2.middle_name, ' ' ,p2.last_name) as fullNameWithEmpId2,\n" +
            "concat(p3.emp_id, ' - ', p3.first_name,' ', p3.middle_name, ' ' ,p3.last_name) as fullNameWithEmpId3,\n" +
            "concat(p4.emp_id, ' - ', p4.first_name,' ', p4.middle_name, ' ' ,p4.last_name) as fullNameWithEmpId4,\n" +
            "concat(p5.emp_id, ' - ', p5.first_name,' ', p5.middle_name, ' ' ,p5.last_name) as fullNameWithEmpId5\n" +
            "from emp_relationship_history er\n" +
            "left join relationship r1 on r1.id=er.relationship_1\n" +
            "left join relationship r2 on r2.id=er.relationship_2\n" +
            "left join relationship r3 on r3.id=er.relationship_3\n" +
            "left join relationship r4 on r4.id=er.relationship_4\n" +
            "left join relationship r5 on r5.id=er.relationship_5\n" +
            "left join person p1 on p1.emp_id=er.relative_1\n" +
            "left join person p2 on p2.emp_id=er.relative_2\n" +
            "left join person p3 on p3.emp_id=er.relative_3\n" +
            "left join person p4 on p4.emp_id=er.relative_4\n" +
            "left join person p5 on p5.emp_id=er.relative_5\n" +
            "where er.emp_id=:empId order by er.effective_date desc\n", nativeQuery = true)
    List<Map<String,String>> getEmpRelationshipHistoryData(@Param("empId") String empId);
    @Query(value = "select ch.seq_no seqNo,ch.effective_date effectiveDate,pay_entity payEntity,pe.value payEntityLabel,pay_group payGroup,pg.value payGroupLabel,\n" +
            "pay_structure payStructure,ps.pay_structure_name payStructureLabel, pay_type payType,\n" +
            "case when pay_type='hs' then 'Hourly / Salaried' else 'Full Time Equivalent' end as payTypeLabel,\n" +
            "case when ch.basic_pay != 0 then 'Yes' else 'No' end override,\n"+
            "IFNULL(ch.basic_pay, 0) AS basicPay, IFNULL(ch.allowances, 0) AS allowances,comments,override from compensation_history ch\n" +
            "left join pay_group pg on pg.id=ch.pay_group\n" +
            "left join pay_entity pe on pe.id=ch.pay_entity\n" +
            "left join pay_structure ps on ps.id=ch.pay_structure\n"+
            "where ch.emp_id=:empId order by ch.effective_date desc\n", nativeQuery = true)
    List<Map<String,String>> getCompensationHistoryData(@Param("empId") String empId);


    @Query(value = "SELECT \n" +
            "    seq_no seqNo,\n" +
            "    emp_id empId,\n" +
            "    DATE(effective_date) effectiveDate,\n" +
            "    clock_group clockGroup,\n" +
            "    cg.clock_group_id clockGroupName,\n" +
            "    attendance_group attendanceGroup,\n" +
            "    attendance_group_name attendanceGroupName,\n" +
            "    can_see_self canSeeSelf,\n" +
            "    attendance_exempt_reason attendanceExemptReason,\n" +
            "    aer.value attendanceExemptReasonValue,\n" +
            "    time_calculation_group timeCalculcationGroup,\n" +
            "    time_calculation_name timeCalculationName,\n" +
            "    comments\n" +
            "FROM emp_attendance_his \n" +
            "left join clock_group cg on cg.id = clock_group\n" +
            "left join attendance_group ag on ag.id=attendance_group\n" +
            "left join attendance_exempt_reason aer on aer.id=attendance_exempt_reason\n" +
            "left join punch_handling_rules phr on phr.id=time_calculation_group\n" +
            "where emp_id=:empId order by effective_date desc", nativeQuery = true)
    List<Map<String,String>> getEmpAttendanceHistory(@Param("empId") String empId);

    @Query(value = "SELECT SUM(COALESCE(allowance_1, 0) + COALESCE(allowance_2, 0) + COALESCE(allowance_3, 0) + COALESCE(allowance_4, 0)+ " +
            "COALESCE(allowance_5, 0) + COALESCE(allowance_6, 0) + COALESCE(allowance_7, 0) + COALESCE(allowance_8, 0)" +
            "+COALESCE(allowance_9, 0) + COALESCE(allowance_10, 0) + COALESCE(allowance_11, 0) + COALESCE(allowance_12, 0)) as allowances, " +
            "case when default_base_pay='min' then min_base_pay when default_base_pay='max' then max_base_pay else mid_point_pay end as basePay " +
            "FROM pay_structure where id=:payId", nativeQuery = true)
    Object[] getTotalAllowance(@Param("payId") int payId);

    @Query(value = "SELECT o.emp_id,org1.id orgLevel1Id,org2.id orgLevel2Id,org3.id orgLevel3Id,org4.id orgLevel4Id," +
            " org1.value orgLevel1, org2.value orgLevel2, org3.value orgLevel3, org4.value orgLevel4,team.team_id AS teamId,team.team_name AS team\n" +
            "  FROM organization o\n" +
            "  LEFT JOIN org1 ON org1.id = o.org_level_1\n" +
            "  LEFT JOIN org2 ON org2.id = o.org_level_2\n" +
            "  LEFT JOIN org3 ON org3.id = o.org_level_3\n" +
            "  LEFT JOIN org4 ON org4.id = o.org_level_4\n" +
            "  LEFT JOIN team ON team.team_id = o.team\n" +
            "  WHERE o.emp_id = :empId",nativeQuery = true)
    Map<String,String> getOrgForEmpId(@Param("empId") String empId);

    @Query(value = "select seq_no seqNo,DATE(effective_date) effectiveDate,document_type documentType,document_description documentDescription,\n" +
            "document_name documentName,document_extension documentExtension,document_size documentSize, DATE(ed.updated_date) updatedDate, ed.updated_by updatedBy,\n" +
            "dt.value documentTypeValue\n" +
            "from emp_documents ed,document_type dt\n" +
            "where ed.document_type = dt.id and emp_id=:empId", nativeQuery = true)
    List<Map<String,String>> getEmpDocuments(@Param("empId") String empId);

    @Query(value = "FROM EmpDocuments where seqNo=:seqNo")
    EmpDocuments getEmpDocumentsBySeqNo(@Param("seqNo") Integer seqNo);
}
