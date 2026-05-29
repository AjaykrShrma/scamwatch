package com.scamwatch.backend.service;

import com.scamwatch.backend.dto.StatsResponse;
import com.scamwatch.backend.enums.ReportStatus;
import com.scamwatch.backend.enums.ScamType;
import com.scamwatch.backend.repository.ScamReportRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StatsService {

    @Autowired
    private ScamReportRepository scamReportRepository;

    public StatsResponse getStats() {
        long totalReports = scamReportRepository.count();
        long totalApproved = scamReportRepository.countByStatus(ReportStatus.APPROVED);
        long totalPending = scamReportRepository.countByStatus(ReportStatus.PENDING);
        double totalAmountLost = scamReportRepository.sumAmountLost();

        long upifraudCount = scamReportRepository.countByScamType(ScamType.UPI_FRAUD);
        long fakeJobCount = scamReportRepository.countByScamType(ScamType.FAKE_JOB);
        long loanAppCount = scamReportRepository.countByScamType(ScamType.LOAN_APP);
        long fakeRentalCount = scamReportRepository.countByScamType(ScamType.FAKE_RENTAL);
        long otpFraudCount = scamReportRepository.countByScamType(ScamType.OTP_FRAUD);
        long investmentScamCount = scamReportRepository.countByScamType(ScamType.INVESTMENT_SCAM);
        long impersonationCount = scamReportRepository.countByScamType(ScamType.IMPERSONATION);
        long otherCount = scamReportRepository.countByScamType(ScamType.OTHER);

        return new StatsResponse(
                totalReports, totalApproved, totalPending, totalAmountLost,
                upifraudCount, fakeJobCount, loanAppCount, fakeRentalCount,
                otpFraudCount, investmentScamCount, impersonationCount, otherCount
        );
    }
}