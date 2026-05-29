package com.scamwatch.backend.dto;

public class StatsResponse {

    private long totalReports;
    private long totalApproved;
    private long totalPending;
    private double totalAmountLost;
    private long upifraudCount;
    private long fakeJobCount;
    private long loanAppCount;
    private long fakeRentalCount;
    private long otpFraudCount;
    private long investmentScamCount;
    private long impersonationCount;
    private long otherCount;

    public StatsResponse(long totalReports, long totalApproved,
                         long totalPending, double totalAmountLost,
                         long upifraudCount, long fakeJobCount,
                         long loanAppCount, long fakeRentalCount,
                         long otpFraudCount, long investmentScamCount,
                         long impersonationCount, long otherCount) {
        this.totalReports = totalReports;
        this.totalApproved = totalApproved;
        this.totalPending = totalPending;
        this.totalAmountLost = totalAmountLost;
        this.upifraudCount = upifraudCount;
        this.fakeJobCount = fakeJobCount;
        this.loanAppCount = loanAppCount;
        this.fakeRentalCount = fakeRentalCount;
        this.otpFraudCount = otpFraudCount;
        this.investmentScamCount = investmentScamCount;
        this.impersonationCount = impersonationCount;
        this.otherCount = otherCount;
    }

    public long getTotalReports() { return totalReports; }
    public long getTotalApproved() { return totalApproved; }
    public long getTotalPending() { return totalPending; }
    public double getTotalAmountLost() { return totalAmountLost; }
    public long getUpifraudCount() { return upifraudCount; }
    public long getFakeJobCount() { return fakeJobCount; }
    public long getLoanAppCount() { return loanAppCount; }
    public long getFakeRentalCount() { return fakeRentalCount; }
    public long getOtpFraudCount() { return otpFraudCount; }
    public long getInvestmentScamCount() { return investmentScamCount; }
    public long getImpersonationCount() { return impersonationCount; }
    public long getOtherCount() { return otherCount; }
}