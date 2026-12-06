package com.ovenstead.insurance.batch.repository;

import com.ovenstead.insurance.batch.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByProductCode(String productCode);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByReference(String reference);
    List<Premium> findByExternalId(String externalId);
    List<Premium> findByAccountId(String accountId);
    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByChannel(String channel);
    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByRegion(String region);
    List<Premium> findByNote(String note);
    List<Premium> findByStatus(String status);
}
