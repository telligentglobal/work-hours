package com.telligent.model.hr;

public record EmpSearchRow(
        Long seqNo,
        String empId,
        String fullName,
        String firstName,
        String middleName,
        String lastName,
        String ssn,
        String serialNo,
        String department,
        String team
) {}