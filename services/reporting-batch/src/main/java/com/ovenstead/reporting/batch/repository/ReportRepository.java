package com.ovenstead.reporting.batch.repository;

import com.ovenstead.reporting.batch.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByAccountId(String accountId);
    List<Report> findByReference(String reference);
    List<Report> findByRegion(String region);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByChannel(String channel);
    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByProductCode(String productCode);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
    List<Report> findByCustomerId(String customerId);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByNote(String note);
    List<Report> findByExternalId(String externalId);
    List<Report> findByCurrency(String currency);
    List<Report> findByStatus(String status);
    List<Report> findByBranchCode(String branchCode);
}
