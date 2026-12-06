package com.ovenstead.reporting.adapter.repository;

import com.ovenstead.reporting.adapter.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByStatus(String status);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
    List<Report> findByChannel(String channel);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByAccountId(String accountId);
    List<Report> findByRegion(String region);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByNote(String note);
    List<Report> findByCustomerId(String customerId);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByProductCode(String productCode);
    List<Report> findByCurrency(String currency);
    List<Report> findByReference(String reference);
    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByExternalId(String externalId);
    List<Report> findByDueDate(LocalDate dueDate);
}
