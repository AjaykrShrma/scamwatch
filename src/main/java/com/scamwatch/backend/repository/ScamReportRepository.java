package com.scamwatch.backend.repository;

import com.scamwatch.backend.entity.ScamReport;
import com.scamwatch.backend.enums.ReportStatus;
import com.scamwatch.backend.enums.ScamType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface ScamReportRepository extends JpaRepository<ScamReport, Long> {

    List<ScamReport> findByStatus(ReportStatus status);

    List<ScamReport> findByScamType(ScamType scamType);

    List<ScamReport> findByCityIgnoreCase(String city);

    @Query("SELECT r FROM ScamReport r WHERE " +
           "LOWER(r.description) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(r.scammerContact) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(r.city) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<ScamReport> searchByKeyword(@Param("keyword") String keyword);
    
    
    long countByStatus(ReportStatus status);

    @Query("SELECT COALESCE(SUM(r.amountLost), 0) FROM ScamReport r WHERE r.status = 'APPROVED'")
    double sumAmountLost();

    long countByScamType(ScamType scamType);
}