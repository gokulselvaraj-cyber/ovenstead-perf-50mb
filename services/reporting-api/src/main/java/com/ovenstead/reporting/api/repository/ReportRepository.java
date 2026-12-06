package com.ovenstead.reporting.api.repository;

import com.ovenstead.reporting.api.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByExternalId(String externalId);
    List<Report> findByProductCode(String productCode);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
    List<Report> findByCurrency(String currency);
    List<Report> findByStatus(String status);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByAccountId(String accountId);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByRegion(String region);
    List<Report> findByReference(String reference);
    List<Report> findByNote(String note);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByCustomerId(String customerId);
    List<Report> findByChannel(String channel);
}
