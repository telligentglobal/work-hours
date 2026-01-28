package com.telligent.app.repository;

import com.telligent.app.model.DailyAttendance;
import com.telligent.app.model.DailyAttendanceId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DailyAttendanceRepository extends JpaRepository<DailyAttendance, DailyAttendanceId> { }
