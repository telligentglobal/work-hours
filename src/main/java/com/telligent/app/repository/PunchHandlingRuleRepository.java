// java
package com.telligent.app.repository;

import com.telligent.app.model.PunchHandlingRule;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PunchHandlingRuleRepository extends JpaRepository<PunchHandlingRule, Integer> {

    // returns all rows where is_active = 1
    List<PunchHandlingRule> findAllByIsActiveTrue();
}