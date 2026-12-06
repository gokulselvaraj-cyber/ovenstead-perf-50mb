package com.ovenstead.reporting.adapter2.repository;

import com.ovenstead.reporting.adapter2.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByChannel(String channel);
    List<Report> findByCustomerId(String customerId);
    List<Report> findByStatus(String status);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByCurrency(String currency);
    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByReference(String reference);
    List<Report> findByProductCode(String productCode);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByNote(String note);
    List<Report> findByAccountId(String accountId);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByExternalId(String externalId);
    List<Report> findByRegion(String region);
}
