package com.telligent.controller;

import com.telligent.model.hr.EmpDocuments;
import com.telligent.repository.HRRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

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
    @GetMapping(value="getEmpDocuments")
    public ResponseEntity<?> getEmpDocuments(@RequestParam("empId") String empID) {
        return ResponseEntity.ok(hrRepository.getEmpDocuments(empID));
    }

    @GetMapping("/empDocument/download/{seqNo}")
    public ResponseEntity<byte[]> download(@PathVariable Integer seqNo) {
        EmpDocuments doc = hrRepository.getEmpDocumentsBySeqNo(seqNo);

        String fileName = (doc.getDocumentName() == null || doc.getDocumentName().isBlank())
                ? ("document" + (doc.getDocumentExtension() != null ? "." + doc.getDocumentExtension() : ""))
                : doc.getDocumentName();

        String encoded = URLEncoder.encode(fileName, StandardCharsets.UTF_8);

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename*=UTF-8''" + encoded)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .contentLength(doc.getDocument() == null ? 0 : doc.getDocument().length)
                .body(doc.getDocument());
    }
}
