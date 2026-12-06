package com.ovenstead.onboarding.worker2.repository;

import com.ovenstead.onboarding.worker2.domain.IdentityCheck;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IdentityCheckRepository {

    Optional<IdentityCheck> findById(String id);

    IdentityCheck save(IdentityCheck value);

    List<IdentityCheck> findByExpiryDate(LocalDate expiryDate);
    List<IdentityCheck> findByStatus(String status);
    List<IdentityCheck> findByDueDate(LocalDate dueDate);
    List<IdentityCheck> findByBranchCode(String branchCode);
    List<IdentityCheck> findByAccountId(String accountId);
    List<IdentityCheck> findByChannel(String channel);
    List<IdentityCheck> findByApprovedBy(String approvedBy);
    List<IdentityCheck> findByEffectiveDate(LocalDate effectiveDate);
    List<IdentityCheck> findByRiskBand(String riskBand);
    List<IdentityCheck> findByReference(String reference);
    List<IdentityCheck> findByCustomerId(String customerId);
    List<IdentityCheck> findByExternalId(String externalId);
    List<IdentityCheck> findByReasonCode(String reasonCode);
    List<IdentityCheck> findByProductCode(String productCode);
    List<IdentityCheck> findByNote(String note);
    List<IdentityCheck> findByRegion(String region);
    List<IdentityCheck> findByCurrency(String currency);
}
