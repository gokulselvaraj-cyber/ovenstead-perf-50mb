package com.ovenstead.onboarding.adapter.repository;

import com.ovenstead.onboarding.adapter.domain.IdentityCheck;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IdentityCheckRepository {

    Optional<IdentityCheck> findById(String id);

    IdentityCheck save(IdentityCheck value);

    List<IdentityCheck> findByProductCode(String productCode);
    List<IdentityCheck> findByBranchCode(String branchCode);
    List<IdentityCheck> findByDueDate(LocalDate dueDate);
    List<IdentityCheck> findByEffectiveDate(LocalDate effectiveDate);
    List<IdentityCheck> findByApprovedBy(String approvedBy);
    List<IdentityCheck> findByRiskBand(String riskBand);
    List<IdentityCheck> findByCustomerId(String customerId);
    List<IdentityCheck> findByNote(String note);
    List<IdentityCheck> findByReasonCode(String reasonCode);
    List<IdentityCheck> findByReference(String reference);
    List<IdentityCheck> findByChannel(String channel);
    List<IdentityCheck> findByExpiryDate(LocalDate expiryDate);
    List<IdentityCheck> findByExternalId(String externalId);
    List<IdentityCheck> findByAccountId(String accountId);
    List<IdentityCheck> findByStatus(String status);
    List<IdentityCheck> findByRegion(String region);
    List<IdentityCheck> findByCurrency(String currency);
}
