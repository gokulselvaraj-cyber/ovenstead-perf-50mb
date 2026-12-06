package com.ovenstead.insurance.events3.repository;

import com.ovenstead.insurance.events3.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByChannel(String channel);
    List<Premium> findByReference(String reference);
    List<Premium> findByProductCode(String productCode);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByAccountId(String accountId);
    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByRegion(String region);
    List<Premium> findByExternalId(String externalId);
    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByStatus(String status);
    List<Premium> findByNote(String note);
}
