package com.ovenstead.reporting.insights.repository;

import com.ovenstead.reporting.insights.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByStatus(String status);
    List<Extract> findByApprovedBy(String approvedBy);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByNote(String note);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByCurrency(String currency);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByRegion(String region);
    List<Extract> findByAccountId(String accountId);
    List<Extract> findByChannel(String channel);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByReference(String reference);
    List<Extract> findByProductCode(String productCode);
}
