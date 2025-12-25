package com.telligent.repository;

import com.telligent.model.timesheet.hours.HoursDTO;
import com.telligent.model.timesheet.hours.ScheduleEntryDTO;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleEntryRepository extends JpaRepository<ScheduleEntryDTO, Integer> {
    void deleteByEmpIdAndPunchDateAndPayCode(String empId, String punchDate, String payCode);
}