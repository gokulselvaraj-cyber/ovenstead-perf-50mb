package com.ovenstead.reporting.insights.repository;

import com.ovenstead.reporting.insights.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByExternalId(String externalId);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByRegion(String region);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByCustomerId(String customerId);
    List<Report> findByReference(String reference);
    List<Report> findByChannel(String channel);
    List<Report> findByCurrency(String currency);
    List<Report> findByProductCode(String productCode);
    List<Report> findByNote(String note);
    List<Report> findByAccountId(String accountId);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByStatus(String status);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
}
