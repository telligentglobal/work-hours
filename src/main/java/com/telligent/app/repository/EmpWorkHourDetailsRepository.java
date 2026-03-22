package com.telligent.app.repository;

import com.telligent.app.dto.EmpWorkHours;
import com.telligent.app.model.EmpWorkHourDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface EmpWorkHourDetailsRepository extends JpaRepository<EmpWorkHourDetails, Long> {

    // exact punch date match (date-only)
    List<EmpWorkHourDetails> findByEmpIdAndPunchDate(String empId, Date punchDate);

    @Query("SELECT e FROM EmpWorkHourDetails e WHERE e.empId = :empId AND e.punchDate = :punchDate ORDER BY e.id DESC")
    Optional<EmpWorkHourDetails> findFirstByEmpIdAndPunchDateInRange(
            @Param("empId") String empId,
            @Param("punchDate") Date punchDate);

    // alternative: find all records for the enrollId within the day's range (safer if punchDate has time)
}



