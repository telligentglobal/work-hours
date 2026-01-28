package com.telligent.app.repository;

import com.telligent.app.model.CheckInOut;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;

public interface CheckInOutRepository extends JpaRepository<CheckInOut, Long> {
    List<CheckInOut> findByIdGreaterThanOrderByIdAsc(Long id);

    List<CheckInOut> findByEnrollIdAndCheckTimeBetweenOrderByCheckTimeAsc(
            String enrollId, LocalDateTime from, LocalDateTime to);
}

