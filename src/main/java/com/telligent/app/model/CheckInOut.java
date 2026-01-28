package com.telligent.app.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "checkinout",
        indexes = {
                @Index(name = "idx_checkinout_enrollid_time", columnList = "enrollid, checktime")
        }
)
public class CheckInOut {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "enrollid", length = 45, nullable = false)
    private String enrollId;

    @Column(name = "checktime", nullable = false)
    private LocalDateTime checkTime;

    @Column(name = "checktype", length = 1, nullable = false)
    private Integer checkType;

    @Column(name = "SN", length = 20)
    private String sn;

    @Column(name = "created_date")
    private LocalDateTime createdDate;

    /* ================= getters & setters ================= */

    public Long getId() {
        return id;
    }

    public String getEnrollId() {
        return enrollId;
    }

    public void setEnrollId(String enrollId) {
        this.enrollId = enrollId;
    }

    public LocalDateTime getCheckTime() {
        return checkTime;
    }

    public void setCheckTime(LocalDateTime checkTime) {
        this.checkTime = checkTime;
    }

    public Integer getCheckType() {
        return checkType;
    }

    public void setCheckType(Integer checkType) {
        this.checkType = checkType;
    }

    public String getSn() {
        return sn;
    }

    public void setSn(String sn) {
        this.sn = sn;
    }

    public LocalDateTime getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(LocalDateTime createdDate) {
        this.createdDate = createdDate;
    }
}
