package com.telligent.repository;

import com.telligent.model.DummyEntity;
import com.telligent.model.Person;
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

    @Query(value = "select seq_no seqNo, effective_date effectiveDate, address_line1 addressLine1, address_line2 addressLine2, zip, work_phone workPhone,work_mobile_phone workMobilePhone, email, comments,city,state from contact contact\n" +
            "where emp_id=:empId order by effective_date desc", nativeQuery = true)
    List<Map<String,String>> getContactData(@Param("empId") int empId);

    @Query(value = "select seq_no seqNo, effective_date effectiveDate, address_line1 addressLine1, address_line2 addressLine2, zip, work_phone workPhone,work_mobile_phone workMobilePhone, email, comments,c.id city,s.id state,c.value cityVal,s.value stateVal from contact_history contact_history \n" +
            "left join city c on c.id=contact_history.city \n" +
            "left join state s on s.id=contact_history.state where emp_id=:empId order by effective_date desc", nativeQuery = true)
    List<Map<String,String>> getContactHistoryData(@Param("empId") int empId);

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
    List<Map<String,String>> getOrganizationHistoryData(@Param("empId") int empId);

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
    List<Map<String,String>> getEmploymentHistoryData(@Param("empId") int empId);
}
