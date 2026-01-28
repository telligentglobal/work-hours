package com.telligent.app.model;

import jakarta.persistence.*;
import jakarta.persistence.criteria.CriteriaBuilder;

@Entity
@Table(name = "batch_job_state")
public class BatchJobState {

    @Id
    @Column(name = "job_name", length = 50)
    private String jobName;

    @Column(name = "last_processed_id", nullable = false)
    private Long lastProcessedId;

    public BatchJobState() {}
    public BatchJobState(String jobName, Long lastProcessedId) {
        this.jobName = jobName;
        this.lastProcessedId = lastProcessedId;
    }

    public String getJobName() { return jobName; }
    public Long getLastProcessedId() { return lastProcessedId; }
    public void setLastProcessedId(Long lastProcessedId) { this.lastProcessedId = lastProcessedId; }
}
