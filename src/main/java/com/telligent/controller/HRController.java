package com.telligent.controller;

import com.telligent.repository.HRRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/hr")
@RestController
public class HRController {

    @Autowired
    HRRepository hrRepository;

    @GetMapping(value="getEmployees")
    public ResponseEntity<?> getEmployees() {
        return ResponseEntity.ok(hrRepository.getEmployees());
    }

    @GetMapping(value="getDisplayPersonData")
    public ResponseEntity<?> getDisplayPersonData(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getDisplayPersonData(empID));
    }

    @GetMapping(value="getContactData")
    public ResponseEntity<?> getContactData(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getContactData(empID));
    }

    @GetMapping(value="getContactHistoryData")
    public ResponseEntity<?> getContactHistoryData(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getContactHistoryData(empID));
    }

    @GetMapping(value="getOrganizationHistoryData")
    public ResponseEntity<?> getOrganizationHistoryData(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getOrganizationHistoryData(empID));
    }

    @GetMapping(value="getEmploymentHistoryData")
    public ResponseEntity<?> getEmploymentHistoryData(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getEmploymentHistoryData(empID));
    }

    @GetMapping(value="getEmpRelationshipHistoryData")
    public ResponseEntity<?> getEmpRelationshipHistoryData(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getEmpRelationshipHistoryData(empID));
    }

    @GetMapping(value="getCompensationHistoryData")
    public ResponseEntity<?> getCompensationHistoryData(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getCompensationHistoryData(empID));
    }
    @GetMapping(value="getEmpAttendanceHistory")
    public ResponseEntity<?> getEmpAttendanceHistory(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getEmpAttendanceHistory(empID));
    }

    @GetMapping(value = "getTotalAllowance")
    public ResponseEntity<?> getTotalAllowance(@RequestParam("payId") int payId) {
        return ResponseEntity.ok(hrRepository.getTotalAllowance(payId));
    }

    @GetMapping(value="getOrgForEmpId")
    public ResponseEntity<?> getOrgForEmpId(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getOrgForEmpId(empID));
    }
}
