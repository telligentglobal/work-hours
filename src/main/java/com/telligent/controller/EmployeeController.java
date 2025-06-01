package com.telligent.controller;

import com.telligent.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/employee")
@RestController
public class EmployeeController {

    @Autowired
    EmployeeRepository employeeRepository;
    @GetMapping(value="getEmployees")
    public ResponseEntity<?> getEmployees() {
        return ResponseEntity.ok(employeeRepository.getEmployees());
    }
}
