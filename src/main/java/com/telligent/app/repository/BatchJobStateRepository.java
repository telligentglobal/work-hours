package com.telligent.app.repository;

import com.telligent.app.model.BatchJobState;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BatchJobStateRepository extends JpaRepository<BatchJobState, String> { }
