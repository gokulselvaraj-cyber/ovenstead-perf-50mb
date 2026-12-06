package com.ovenstead.insurance.worker.repository;

import com.ovenstead.insurance.worker.domain.Premium;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PremiumRepository {

    Optional<Premium> findById(String id);

    Premium save(Premium value);

    List<Premium> findByEffectiveDate(LocalDate effectiveDate);
    List<Premium> findByRiskBand(String riskBand);
    List<Premium> findByExpiryDate(LocalDate expiryDate);
    List<Premium> findByProductCode(String productCode);
    List<Premium> findByReasonCode(String reasonCode);
    List<Premium> findByApprovedBy(String approvedBy);
    List<Premium> findByCustomerId(String customerId);
    List<Premium> findByNote(String note);
    List<Premium> findByCurrency(String currency);
    List<Premium> findByReference(String reference);
    List<Premium> findByChannel(String channel);
    List<Premium> findByBranchCode(String branchCode);
    List<Premium> findByExternalId(String externalId);
    List<Premium> findByAccountId(String accountId);
    List<Premium> findByRegion(String region);
    List<Premium> findByDueDate(LocalDate dueDate);
    List<Premium> findByStatus(String status);
}
