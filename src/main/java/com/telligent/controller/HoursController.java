// src/main/java/com/telligent/controller/HoursController.java
package com.telligent.controller;

import com.telligent.model.timesheet.hours.HoursDTO;
import com.telligent.service.HoursService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/timesheet/hours")
public class HoursController {

    private final HoursService service;

    public HoursController(HoursService service) {
        this.service = service;
    }

    @PostMapping(value = "save")
    public ResponseEntity<?> saveTimeSheetHours(@RequestBody List<HoursDTO> entries) {
        try{
            return ResponseEntity.ok(service.saveOrUpdate(entries));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(e.getCause().getCause().getMessage());
        }
    }

    @GetMapping
    public List<HoursDTO> list() {
        return service.findAll();
    }
}