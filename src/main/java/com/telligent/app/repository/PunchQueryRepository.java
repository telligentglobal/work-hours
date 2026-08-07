package com.telligent.app.repository;

import com.telligent.app.dto.PunchRow;
import com.telligent.app.model.CheckInOut;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface PunchQueryRepository extends Repository<CheckInOut, Long> {

    @Query("""
        select new com.telligent.app.dto.PunchRow(
            a.id,
            o.empId,
            a.checkTime,
            a.checkType,
            a.sn,
            phr.id,
            phr.timeCalculationMethod
        )
        from CheckInOut a
            left join Organization o on o.seqNo = cast(a.enrollId as integer)
            left join EmpAttendance ea on ea.empId = o.empId
            left join PunchHandlingRule phr on ea.timeCalculationGroup = phr.id
        where a.id > :id
          and a.enrollId = :enrollId
        order by a.enrollId, a.checkTime
    """)
    List<PunchRow> fetchPunchRows(@Param("id") Long id,
                                  @Param("enrollId") String enrollId);
}
