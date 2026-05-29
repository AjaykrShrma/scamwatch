package com.scamwatch.backend.controller;


import com.scamwatch.backend.dto.ScamReportResponse;
import com.scamwatch.backend.service.ScamReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
public class AdminController {

    @Autowired
    private ScamReportService scamReportService;

    // Get all pending reports
    @GetMapping("/reports/pending")
    public ResponseEntity<List<ScamReportResponse>> getPending() {
        return ResponseEntity.ok(scamReportService.getPendingReports());
    }

    // Approve report
    @PutMapping("/reports/{id}/approve")
    public ResponseEntity<ScamReportResponse> approve(@PathVariable Long id) {
        return ResponseEntity.ok(scamReportService.approveReport(id));
    }

    // Reject report
    @PutMapping("/reports/{id}/reject")
    public ResponseEntity<ScamReportResponse> reject(@PathVariable Long id) {
        return ResponseEntity.ok(scamReportService.rejectReport(id));
    }
}