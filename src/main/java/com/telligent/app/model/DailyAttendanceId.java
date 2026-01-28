package com.telligent.app.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

@Embeddable
public class DailyAttendanceId implements Serializable {
    private String enrollId;
    private LocalDate workDate;

    public DailyAttendanceId() {}
    public DailyAttendanceId(String enrollId, LocalDate workDate) {
        this.enrollId = enrollId;
        this.workDate = workDate;
    }

    public String getEnrollId() { return enrollId; }
    public LocalDate getWorkDate() { return workDate; }

    @Override public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof DailyAttendanceId that)) return false;
        return Objects.equals(enrollId, that.enrollId) && Objects.equals(workDate, that.workDate);
    }
    @Override public int hashCode() { return Objects.hash(enrollId, workDate); }
}

