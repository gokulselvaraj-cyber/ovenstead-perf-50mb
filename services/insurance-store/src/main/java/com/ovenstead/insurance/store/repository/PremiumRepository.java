package com.ovenstead.insurance.store.repository;

import com.ovenstead.insurance.store.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByRegion(String region);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByNote(String note);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByExternalId(String externalId);
    List<Premium> findByAccountId(String accountId);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByReference(String reference);
    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByChannel(String channel);
    List<Premium> findByStatus(String status);
    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByProductCode(String productCode);
}
