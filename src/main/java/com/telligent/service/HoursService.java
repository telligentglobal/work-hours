package com.telligent.service;

import com.telligent.model.timesheet.hours.HoursDTO;
import com.telligent.repository.HoursRepository;
import com.telligent.util.DateUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class HoursService {

    private final HoursRepository repo;

    public HoursService(HoursRepository repo) {
        this.repo = repo;
    }



    public List<HoursDTO> findAll() {
        return repo.findAll();
    }

    public List<HoursDTO> saveOrUpdate(List<HoursDTO> dtos) {
        // Use a map to keep only the latest DTO for each unique key
        Map<String, HoursDTO> uniqueMap = new HashMap<>();
        for (HoursDTO dto : dtos) {
            if (dto.getEmpId() != null && !dto.getEmpId().isEmpty()
                && dto.getPunchDate() != null && !dto.getPunchDate().isEmpty()
                && dto.getTimeType() != null && !dto.getTimeType().isEmpty()) {
                String key = dto.getEmpId() + "|" + dto.getPunchDate() + "|" + dto.getTimeType();
                uniqueMap.put(key, dto); // overrides previous if duplicate
            }
        }
        // Delete existing records for each unique key
        for (String key : uniqueMap.keySet()) {
            String[] parts = key.split("\\|");
            repo.deleteByEmpIdAndPunchDateAndTimeType(parts[0], parts[1], parts[2]);
        }
        // Prepare DTOs for insertion
        List<HoursDTO> toInsert = new ArrayList<>();
        for (HoursDTO dto : uniqueMap.values()) {
            String punchDate = dto.getPunchDate();
            LocalDateTime checkinTime = dto.getCheckInTime() != null && !dto.getCheckInTime().isEmpty()
                ? DateUtil.addHoursToDate(punchDate, dto.getCheckInTime())
                : null;
            String checkinTimeStr = checkinTime != null ? checkinTime.toString() : null;
            dto.setCheckInTime(checkinTimeStr);
            LocalDateTime checkoutTime = dto.getCheckOutTime() != null && !dto.getCheckOutTime().isEmpty()
                ? DateUtil.addHoursToDate(punchDate, dto.getCheckOutTime())
                : null;
            String checkoutTimeStr = checkoutTime != null ? checkoutTime.toString() : null;
            dto.setCheckOutTime(checkoutTimeStr);
            LocalDateTime breakinTime = dto.getBreakIn() != null && !dto.getBreakIn().isEmpty()
                ? DateUtil.addHoursToDate(punchDate, dto.getBreakIn())
                : null;
            String breakinTimeStr = breakinTime != null ? breakinTime.toString() : null;
            dto.setBreakIn(breakinTimeStr);
            LocalDateTime breakoutTime = dto.getBreakOut() != null && !dto.getBreakOut().isEmpty()
                ? DateUtil.addHoursToDate(punchDate, dto.getBreakOut())
                : null;
            String breakoutTimeStr = breakoutTime != null ? breakoutTime.toString() : null;
            dto.setBreakOut(breakoutTimeStr);
            toInsert.add(dto);
        }
        return repo.saveAll(toInsert);
    }
}