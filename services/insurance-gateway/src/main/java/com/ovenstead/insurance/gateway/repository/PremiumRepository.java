package com.ovenstead.insurance.gateway.repository;

import com.ovenstead.insurance.gateway.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByNote(String note);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByChannel(String channel);
    List<Premium> findByReference(String reference);
    List<Premium> findByStatus(String status);
    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByRegion(String region);
    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByAccountId(String accountId);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByProductCode(String productCode);
    List<Premium> findByExternalId(String externalId);
}
