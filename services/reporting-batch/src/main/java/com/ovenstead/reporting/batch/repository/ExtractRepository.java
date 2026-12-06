package com.ovenstead.reporting.batch.repository;

import com.ovenstead.reporting.batch.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByRegion(String region);
    List<Extract> findByStatus(String status);
    List<Extract> findByProductCode(String productCode);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByReference(String reference);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByCurrency(String currency);
    List<Extract> findByAccountId(String accountId);
    List<Extract> findByChannel(String channel);
    List<Extract> findByNote(String note);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByApprovedBy(String approvedBy);
}
