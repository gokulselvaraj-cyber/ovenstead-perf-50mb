package com.ovenstead.insurance.rules.repository;

import com.ovenstead.insurance.rules.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByProductCode(String productCode);
    List<Premium> findByReference(String reference);
    List<Premium> findByNote(String note);
    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByRegion(String region);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByChannel(String channel);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByStatus(String status);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByAccountId(String accountId);
    List<Premium> findByExternalId(String externalId);
}
