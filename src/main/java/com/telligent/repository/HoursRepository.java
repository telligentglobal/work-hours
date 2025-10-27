package com.telligent.repository;

import com.telligent.model.timesheet.hours.HoursDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface HoursRepository extends JpaRepository<HoursDTO, Integer> {
    void deleteByEmpIdAndPunchDateAndTimeType(String empId, String punchDate, String timeType);
}