package com.scamwatch.backend.dto;

import com.scamwatch.backend.enums.ScamType;

public class ScamReportRequest {

    private ScamType scamType;
    private String description;
    private String scammerContact;
    private Double amountLost;
    private String city;

    public ScamType getScamType() { return scamType; }
    public String getDescription() { return description; }
    public String getScammerContact() { return scammerContact; }
    public Double getAmountLost() { return amountLost; }
    public String getCity() { return city; }

    public void setScamType(ScamType scamType) { this.scamType = scamType; }
    public void setDescription(String description) { this.description = description; }
    public void setScammerContact(String scammerContact) { this.scammerContact = scammerContact; }
    public void setAmountLost(Double amountLost) { this.amountLost = amountLost; }
    public void setCity(String city) { this.city = city; }
}