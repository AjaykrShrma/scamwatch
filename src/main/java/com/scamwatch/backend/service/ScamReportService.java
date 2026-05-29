package com.scamwatch.backend.service;

import com.scamwatch.backend.dto.ScamReportRequest;
import com.scamwatch.backend.dto.ScamReportResponse;
import com.scamwatch.backend.entity.ScamReport;
import com.scamwatch.backend.entity.User;
import com.scamwatch.backend.enums.ReportStatus;
import com.scamwatch.backend.enums.ScamType;
import com.scamwatch.backend.repository.ScamReportRepository;
import com.scamwatch.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScamReportService {

    @Autowired
    private ScamReportRepository scamReportRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private AiService aiService;

    // Submit new report
    public ScamReportResponse submitReport(ScamReportRequest request, String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Call Claude AI
        String[] aiResult = aiService.analyzeScamReport(
                request.getDescription(),
                request.getScamType().name()
        );

        int riskScore = 5;
        try { riskScore = Integer.parseInt(aiResult[0]); } catch (Exception ignored) {}
        String summary = aiResult[1];

        ScamReport report = new ScamReport();
        report.setUser(user);
        report.setScamType(request.getScamType());
        report.setDescription(request.getDescription());
        report.setScammerContact(request.getScammerContact());
        report.setAmountLost(request.getAmountLost());
        report.setCity(request.getCity());
        report.setAiRiskScore(riskScore);
        report.setAiSummary(summary);

        ScamReport saved = scamReportRepository.save(report);
        return mapToResponse(saved);
    }

    // Get all approved reports
    public List<ScamReportResponse> getAllApprovedReports() {
        return scamReportRepository.findByStatus(ReportStatus.APPROVED)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Get report by id
    public ScamReportResponse getReportById(Long id) {
        ScamReport report = scamReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
        return mapToResponse(report);
    }

    // Search reports
    public List<ScamReportResponse> searchReports(String keyword) {
        return scamReportRepository.searchByKeyword(keyword)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Filter by type
    public List<ScamReportResponse> getReportsByType(ScamType scamType) {
        return scamReportRepository.findByScamType(scamType)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Filter by city
    public List<ScamReportResponse> getReportsByCity(String city) {
        return scamReportRepository.findByCityIgnoreCase(city)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Upvote
    public ScamReportResponse upvoteReport(Long id) {
        ScamReport report = scamReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
        report.setUpvotes(report.getUpvotes() + 1);
        return mapToResponse(scamReportRepository.save(report));
    }

    // Admin — approve report
    public ScamReportResponse approveReport(Long id) {
        ScamReport report = scamReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
        report.setStatus(ReportStatus.APPROVED);
        return mapToResponse(scamReportRepository.save(report));
    }

    // Admin — reject report
    public ScamReportResponse rejectReport(Long id) {
        ScamReport report = scamReportRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Report not found"));
        report.setStatus(ReportStatus.REJECTED);
        return mapToResponse(scamReportRepository.save(report));
    }

    // Admin — get pending reports
    public List<ScamReportResponse> getPendingReports() {
        return scamReportRepository.findByStatus(ReportStatus.PENDING)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    // Map entity to response
    private ScamReportResponse mapToResponse(ScamReport report) {
        return new ScamReportResponse(
                report.getId(),
                report.getUser() != null ? report.getUser().getName() : "Anonymous",
                report.getScamType(),
                report.getDescription(),
                report.getScammerContact(),
                report.getAmountLost(),
                report.getCity(),
                report.getStatus(),
                report.getAiRiskScore(),
                report.getAiSummary(),
                report.getUpvotes(),
                report.getCreatedAt()
        );
    }
}