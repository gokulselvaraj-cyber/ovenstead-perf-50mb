package com.ovenstead.insurance.adapter.repository;

import com.ovenstead.insurance.adapter.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByAccountId(String accountId);
    List<Premium> findByReference(String reference);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByProductCode(String productCode);
    List<Premium> findByStatus(String status);
    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByRegion(String region);
    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByChannel(String channel);
    List<Premium> findByExternalId(String externalId);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByNote(String note);
}
