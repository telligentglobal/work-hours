package com.telligent.app.model;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

import java.time.LocalDateTime;

@Entity
@Table(name = "daily_attendance")
public class DailyAttendance {

    @EmbeddedId
    private DailyAttendanceId id;

    @Column(name = "first_in")
    private LocalDateTime firstIn;

    @Column(name = "last_out")
    private LocalDateTime lastOut;

    @Column(name = "break_minutes", nullable = false)
    private int breakMinutes;

    @Column(name = "gross_minutes", nullable = false)
    private int grossMinutes;

    @Column(name = "net_minutes", nullable = false)
    private int netMinutes;

    @Column(name = "last_updated", nullable = false)
    private LocalDateTime lastUpdated;

    public DailyAttendance() {}
    public DailyAttendance(DailyAttendanceId id) { this.id = id; }

    public DailyAttendanceId getId() { return id; }
    public LocalDateTime getFirstIn() { return firstIn; }
    public void setFirstIn(LocalDateTime firstIn) { this.firstIn = firstIn; }
    public LocalDateTime getLastOut() { return lastOut; }
    public void setLastOut(LocalDateTime lastOut) { this.lastOut = lastOut; }
    public int getBreakMinutes() { return breakMinutes; }
    public void setBreakMinutes(int breakMinutes) { this.breakMinutes = breakMinutes; }
    public int getGrossMinutes() { return grossMinutes; }
    public void setGrossMinutes(int grossMinutes) { this.grossMinutes = grossMinutes; }
    public int getNetMinutes() { return netMinutes; }
    public void setNetMinutes(int netMinutes) { this.netMinutes = netMinutes; }
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}
