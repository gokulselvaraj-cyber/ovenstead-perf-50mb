package com.ovenstead.reporting.api2.repository;

import com.ovenstead.reporting.api2.domain.Report;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReportRepository {

    Optional<Report> findById(String id);

    Report save(Report value);

    List<Report> findByApprovedBy(String approvedBy);
    List<Report> findByExpiryDate(LocalDate expiryDate);
    List<Report> findByCustomerId(String customerId);
    List<Report> findByDueDate(LocalDate dueDate);
    List<Report> findByProductCode(String productCode);
    List<Report> findByStatus(String status);
    List<Report> findByReference(String reference);
    List<Report> findByNote(String note);
    List<Report> findByExternalId(String externalId);
    List<Report> findByChannel(String channel);
    List<Report> findByRiskBand(String riskBand);
    List<Report> findByBranchCode(String branchCode);
    List<Report> findByCurrency(String currency);
    List<Report> findByEffectiveDate(LocalDate effectiveDate);
    List<Report> findByAccountId(String accountId);
    List<Report> findByReasonCode(String reasonCode);
    List<Report> findByRegion(String region);
}
