package com.ovenstead.reporting.api.repository;

import com.ovenstead.reporting.api.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByCurrency(String currency);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByRegion(String region);
    List<Extract> findByAccountId(String accountId);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByProductCode(String productCode);
    List<Extract> findByStatus(String status);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByApprovedBy(String approvedBy);
    List<Extract> findByReference(String reference);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByChannel(String channel);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByNote(String note);
    List<Extract> findByBranchCode(String branchCode);
}
