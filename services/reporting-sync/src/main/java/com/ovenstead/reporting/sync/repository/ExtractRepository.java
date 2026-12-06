package com.ovenstead.reporting.sync.repository;

import com.ovenstead.reporting.sync.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByCurrency(String currency);
    List<Extract> findByRegion(String region);
    List<Extract> findByAccountId(String accountId);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByNote(String note);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByProductCode(String productCode);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByStatus(String status);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByApprovedBy(String approvedBy);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByReference(String reference);
    List<Extract> findByChannel(String channel);
}
