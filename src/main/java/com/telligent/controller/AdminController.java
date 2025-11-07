package com.telligent.controller;

import com.telligent.repository.AdminRepository;
import com.telligent.repository.HRRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/admin")
@RestController
public class AdminController {

    @Autowired
    AdminRepository adminRepository;

    @GetMapping(value="getCities")
    public ResponseEntity<?> getCities() {
        return ResponseEntity.ok(adminRepository.getCities());
    }

    @GetMapping(value="getCitiesInState")
    public ResponseEntity<?> getCitiesInState(@RequestParam("stateId") int stateId) {
        return ResponseEntity.ok(adminRepository.getCitiesInState(stateId));
    }

    @GetMapping(value="getStates")
    public ResponseEntity<?> getStates() {
        return ResponseEntity.ok(adminRepository.getStates());
    }

    @GetMapping(value="getTeams")
    public ResponseEntity<?> getTeams() {
        return ResponseEntity.ok(adminRepository.getTeams());
    }

    @GetMapping(value="getPayGroups")
    public ResponseEntity<?> getPayGroups() {
        return ResponseEntity.ok(adminRepository.getPayGroups());
    }

    @GetMapping(value="getPayEntities")
    public ResponseEntity<?> getPayEntities() {
        return ResponseEntity.ok(adminRepository.getPayEntities());
    }

    @GetMapping(value="getPayStructures")
    public ResponseEntity<?> getPayStructures() {
        return ResponseEntity.ok(adminRepository.getPayStructures());
    }

    @GetMapping(value="getClocks")
    public ResponseEntity<?> getClocks() {
        return ResponseEntity.ok(adminRepository.getClocks());
    }

    @GetMapping(value="getParentClockGroups")
    public ResponseEntity<?> getParentClockGroups() {
        return ResponseEntity.ok(adminRepository.getParentClockGroups());
    }

}
