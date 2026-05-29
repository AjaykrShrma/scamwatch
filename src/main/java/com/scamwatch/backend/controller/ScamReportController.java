package com.scamwatch.backend.controller;

import com.scamwatch.backend.dto.ScamReportRequest;
import com.scamwatch.backend.dto.ScamReportResponse;
import com.scamwatch.backend.enums.ScamType;
import com.scamwatch.backend.service.ScamReportService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class ScamReportController {

    @Autowired
    private ScamReportService scamReportService;

    // Submit report — requires login
    @PostMapping("/reports")
    public ResponseEntity<ScamReportResponse> submitReport(
            @RequestBody ScamReportRequest request,
            Authentication authentication) {
        String email = authentication.getName();
        return ResponseEntity.ok(scamReportService.submitReport(request, email));
    }

    // Get all approved reports — public
    @GetMapping("/reports")
    public ResponseEntity<List<ScamReportResponse>> getAllReports() {
        return ResponseEntity.ok(scamReportService.getAllApprovedReports());
    }

    // Get single report — public
    @GetMapping("/reports/{id}")
    public ResponseEntity<ScamReportResponse> getReport(@PathVariable Long id) {
        return ResponseEntity.ok(scamReportService.getReportById(id));
    }

    // Search — public
    @GetMapping("/reports/search")
    public ResponseEntity<List<ScamReportResponse>> search(@RequestParam String q) {
        return ResponseEntity.ok(scamReportService.searchReports(q));
    }

    // Filter by type — public
    @GetMapping("/reports/type/{scamType}")
    public ResponseEntity<List<ScamReportResponse>> getByType(
            @PathVariable ScamType scamType) {
        return ResponseEntity.ok(scamReportService.getReportsByType(scamType));
    }

    // Filter by city — public
    @GetMapping("/reports/city/{city}")
    public ResponseEntity<List<ScamReportResponse>> getByCity(@PathVariable String city) {
        return ResponseEntity.ok(scamReportService.getReportsByCity(city));
    }

    // Upvote — public
    @PostMapping("/reports/{id}/upvote")
    public ResponseEntity<ScamReportResponse> upvote(@PathVariable Long id) {
        return ResponseEntity.ok(scamReportService.upvoteReport(id));
    }

//    // Admin — get pending
//    @GetMapping("/admin/reports/pending")
//    public ResponseEntity<List<ScamReportResponse>> getPending() {
//        return ResponseEntity.ok(scamReportService.getPendingReports());
//    }
//
//    // Admin — approve
//    @PutMapping("/admin/reports/{id}/approve")
//    public ResponseEntity<ScamReportResponse> approve(@PathVariable Long id) {
//        return ResponseEntity.ok(scamReportService.approveReport(id));
//    }
//
//    // Admin — reject
//    @PutMapping("/admin/reports/{id}/reject")
//    public ResponseEntity<ScamReportResponse> reject(@PathVariable Long id) {
//        return ResponseEntity.ok(scamReportService.rejectReport(id));
//    }
}