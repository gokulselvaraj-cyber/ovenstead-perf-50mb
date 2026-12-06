package com.ovenstead.reporting.core.repository;

import com.ovenstead.reporting.core.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByApprovedBy(String approvedBy);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByAccountId(String accountId);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByProductCode(String productCode);
    List<Extract> findByChannel(String channel);
    List<Extract> findByReference(String reference);
    List<Extract> findByNote(String note);
    List<Extract> findByRegion(String region);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByCurrency(String currency);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByStatus(String status);
}
