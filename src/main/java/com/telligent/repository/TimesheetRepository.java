package com.telligent.repository;

import com.telligent.model.DummyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface TimesheetRepository extends JpaRepository<DummyEntity, Long> {

    @Query(value = "select punch_date punchDate,pc.pay_code timeType,work_hours workHours," +
            " DATE_FORMAT(check_in_time , '%H:%i:%s') checkInTime,DATE_FORMAT(check_out_time , '%H:%i:%s') checkOutTime, " +
            " DATE_FORMAT(break_out , '%H:%i:%s') breakOut,DATE_FORMAT(break_in , '%H:%i:%s') breakIn, break_hours breakHours, "+
            " comments, no_of_valid_punches valid, no_of_reject_punches rejected, shift_no shiftNo "+
            " from emp_work_hour_details emp,pay_code pc " +
            " where emp_id=:empId and pc.id = emp.time_type and punch_date between :startDate and :endDate order by punch_date asc", nativeQuery = true)
    List<Map<String,String>> getTimesheetData(@Param("empId") String empId, @Param("startDate") String startDate, @Param("endDate") String endDate);
}
