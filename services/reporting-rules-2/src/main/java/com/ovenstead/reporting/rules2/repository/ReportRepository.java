package com.ovenstead.reporting.rules2.repository;

import com.ovenstead.reporting.rules2.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByProductCode(String productCode);
    List<Report> findByChannel(String channel);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByAccountId(String accountId);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByExternalId(String externalId);
    List<Report> findByCustomerId(String customerId);
    List<Report> findByNote(String note);
    List<Report> findByStatus(String status);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByReference(String reference);
    List<Report> findByCurrency(String currency);
    List<Report> findByRegion(String region);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
}
