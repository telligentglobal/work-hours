// src/main/java/com/telligent/controller/HoursController.java
package com.telligent.controller;

import com.telligent.model.timesheet.hours.HoursDTO;
import com.telligent.service.HoursService;
import org.springframework.http.HttpStatus;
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
    @ResponseStatus(HttpStatus.CREATED)
    public List<HoursDTO> saveTimeSheetHours(@RequestBody List<HoursDTO> entries) {
        return service.saveOrUpdate(entries);
    }

    @GetMapping
    public List<HoursDTO> list() {
        return service.findAll();
    }
}