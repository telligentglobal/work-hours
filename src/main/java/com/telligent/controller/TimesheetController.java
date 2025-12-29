package com.telligent.controller;

import com.telligent.repository.HRRepository;
import com.telligent.repository.TimesheetRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/timesheet")
@RestController
public class TimesheetController {

    @Autowired
    TimesheetRepository timesheetRepository;

    @GetMapping(value = "getTimesheetData")
    public ResponseEntity<?> getTimesheetData(@RequestParam("empId") String empId,@RequestParam("startDate") String startDate,@RequestParam("endDate") String endDate) {
        return ResponseEntity.ok(timesheetRepository.getTimesheetData(empId,startDate,endDate));
    }




}
