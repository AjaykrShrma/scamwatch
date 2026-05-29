package com.scamwatch.backend.entity;

import com.scamwatch.backend.enums.ScamType;
import com.scamwatch.backend.enums.ReportStatus;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "scam_reports")
public class ScamReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ScamType scamType;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;

    @Column(name = "scammer_contact")
    private String scammerContact;

    @Column(name = "amount_lost")
    private Double amountLost;

    private String city;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ReportStatus status;

    @Column(name = "ai_risk_score")
    private Integer aiRiskScore;

    @Column(name = "ai_summary", columnDefinition = "TEXT")
    private String aiSummary;

    @Column(nullable = false)
    private Integer upvotes;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.status = ReportStatus.PENDING;
        this.upvotes = 0;
    }

    // Getters
    public Long getId() { return id; }
    public User getUser() { return user; }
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

    // Setters
    public void setId(Long id) { this.id = id; }
    public void setUser(User user) { this.user = user; }
    public void setScamType(ScamType scamType) { this.scamType = scamType; }
    public void setDescription(String description) { this.description = description; }
    public void setScammerContact(String scammerContact) { this.scammerContact = scammerContact; }
    public void setAmountLost(Double amountLost) { this.amountLost = amountLost; }
    public void setCity(String city) { this.city = city; }
    public void setStatus(ReportStatus status) { this.status = status; }
    public void setAiRiskScore(Integer aiRiskScore) { this.aiRiskScore = aiRiskScore; }
    public void setAiSummary(String aiSummary) { this.aiSummary = aiSummary; }
    public void setUpvotes(Integer upvotes) { this.upvotes = upvotes; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    // Builder
    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private User user;
        private ScamType scamType;
        private String description;
        private String scammerContact;
        private Double amountLost;
        private String city;

        public Builder user(User user) { this.user = user; return this; }
        public Builder scamType(ScamType scamType) { this.scamType = scamType; return this; }
        public Builder description(String description) { this.description = description; return this; }
        public Builder scammerContact(String scammerContact) { this.scammerContact = scammerContact; return this; }
        public Builder amountLost(Double amountLost) { this.amountLost = amountLost; return this; }
        public Builder city(String city) { this.city = city; return this; }

        public ScamReport build() {
            ScamReport report = new ScamReport();
            report.setUser(this.user);
            report.setScamType(this.scamType);
            report.setDescription(this.description);
            report.setScammerContact(this.scammerContact);
            report.setAmountLost(this.amountLost);
            report.setCity(this.city);
            return report;
        }
    }
}