package com.ovenstead.reporting.adapter2.repository;

import com.ovenstead.reporting.adapter2.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByAccountId(String accountId);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByReference(String reference);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByChannel(String channel);
    List<Extract> findByCurrency(String currency);
    List<Extract> findByProductCode(String productCode);
    List<Extract> findByStatus(String status);
    List<Extract> findByNote(String note);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByRegion(String region);
    List<Extract> findByApprovedBy(String approvedBy);
}
