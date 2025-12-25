package com.telligent.service;

import com.telligent.model.timesheet.hours.ScheduleEntryDTO;
import com.telligent.repository.ScheduleEntryRepository;
import com.telligent.util.DateUtil;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Transactional
public class ScheduleEntryService {

    private final ScheduleEntryRepository repo;

    public ScheduleEntryService(ScheduleEntryRepository repo) {
        this.repo = repo;
    }



    public List<ScheduleEntryDTO> findAll() {
        return repo.findAll();
    }

    public List<ScheduleEntryDTO> saveOrUpdate(List<ScheduleEntryDTO> dtos) {
        // Use a map to keep only the latest DTO for each unique key
        Map<String, ScheduleEntryDTO> uniqueMap = new HashMap<>();
        for (ScheduleEntryDTO dto : dtos) {
            if (dto.getEmpId() != null && !dto.getEmpId().isEmpty()
                && dto.getPunchDate() != null && !dto.getPunchDate().isEmpty()
                && dto.getPayCode() != null && !dto.getPayCode().isEmpty()) {
                String key = dto.getEmpId() + "|" + dto.getPunchDate() + "|" + dto.getPayCode();
                uniqueMap.put(key, dto); // overrides previous if duplicate
            }
        }
        // Delete existing records for each unique key
        for (String key : uniqueMap.keySet()) {
            String[] parts = key.split("\\|");
            repo.deleteByEmpIdAndPunchDateAndPayCode(parts[0], parts[1], parts[2]);
        }
        // Prepare DTOs for insertion
        List<ScheduleEntryDTO> toInsert = new ArrayList<>();
        for (ScheduleEntryDTO dto : uniqueMap.values()) {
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