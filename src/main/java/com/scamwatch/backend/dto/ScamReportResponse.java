package com.scamwatch.backend.dto;

import com.scamwatch.backend.enums.ReportStatus;
import com.scamwatch.backend.enums.ScamType;
import java.time.LocalDateTime;

public class ScamReportResponse {

    private Long id;
    private String reportedBy;
    private ScamType scamType;
    private String description;
    private String scammerContact;
    private Double amountLost;
    private String city;
    private ReportStatus status;
    private Integer aiRiskScore;
    private String aiSummary;
    private Integer upvotes;
    private LocalDateTime createdAt;

    public ScamReportResponse(Long id, String reportedBy, ScamType scamType,
                               String description, String scammerContact,
                               Double amountLost, String city,
                               ReportStatus status, Integer aiRiskScore,
                               String aiSummary, Integer upvotes,
                               LocalDateTime createdAt) {
        this.id = id;
        this.reportedBy = reportedBy;
        this.scamType = scamType;
        this.description = description;
        this.scammerContact = scammerContact;
        this.amountLost = amountLost;
        this.city = city;
        this.status = status;
        this.aiRiskScore = aiRiskScore;
        this.aiSummary = aiSummary;
        this.upvotes = upvotes;
        this.createdAt = createdAt;
    }

    public Long getId() { return id; }
    public String getReportedBy() { return reportedBy; }
    public ScamType getScamType() { return scamType; }
    public String getDescription() { return description; }
    public String getScammerContact() { return scammerContact; }
    public Double getAmountLost() { return amountLost; }
    public String getCity() { return city; }
    public ReportStatus getStatus() { return status; }
    public Integer getAiRiskScore() { return aiRiskScore; }
    public String getAiSummary() { return aiSummary; }
    public Integer getUpvotes() { return upvotes; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}