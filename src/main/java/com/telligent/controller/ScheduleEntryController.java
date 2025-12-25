// src/main/java/com/telligent/controller/HoursController.java
package com.telligent.controller;

import com.telligent.model.timesheet.hours.ScheduleEntryDTO;
import com.telligent.service.ScheduleEntryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timesheet/scheduleEntry")
public class ScheduleEntryController {

    private final ScheduleEntryService service;

    public ScheduleEntryController(ScheduleEntryService service) {
        this.service = service;
    }

    @PostMapping(value = "save")
    public ResponseEntity<?> saveTimeSheetHours(@RequestBody List<ScheduleEntryDTO> entries) {
        try{
            return ResponseEntity.ok(service.saveOrUpdate(entries));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getCause().getCause().getMessage());
        }
    }

    @GetMapping
    public List<ScheduleEntryDTO> list() {
        return service.findAll();
    }
}