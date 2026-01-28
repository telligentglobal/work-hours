package com.telligent.app.dto;

import java.time.LocalDateTime;

public record PunchRow(
        Long id,
        String enrollId,
        LocalDateTime checkTime,
        int checkType,
        String sn,
        Integer punchHandlingRuleId,
        String timeCalculationMethod
) {}
