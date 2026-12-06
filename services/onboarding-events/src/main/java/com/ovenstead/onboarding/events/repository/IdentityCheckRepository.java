package com.ovenstead.onboarding.events.repository;

import com.ovenstead.onboarding.events.domain.IdentityCheck;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IdentityCheckRepository {

    Optional<IdentityCheck> findById(String id);

    IdentityCheck save(IdentityCheck value);

    List<IdentityCheck> findByExternalId(String externalId);
    List<IdentityCheck> findByExpiryDate(LocalDate expiryDate);
    List<IdentityCheck> findByDueDate(LocalDate dueDate);
    List<IdentityCheck> findByEffectiveDate(LocalDate effectiveDate);
    List<IdentityCheck> findByRegion(String region);
    List<IdentityCheck> findByBranchCode(String branchCode);
    List<IdentityCheck> findByCustomerId(String customerId);
    List<IdentityCheck> findByReference(String reference);
    List<IdentityCheck> findByApprovedBy(String approvedBy);
    List<IdentityCheck> findByNote(String note);
    List<IdentityCheck> findByReasonCode(String reasonCode);
    List<IdentityCheck> findByProductCode(String productCode);
    List<IdentityCheck> findByChannel(String channel);
    List<IdentityCheck> findByAccountId(String accountId);
    List<IdentityCheck> findByStatus(String status);
    List<IdentityCheck> findByRiskBand(String riskBand);
    List<IdentityCheck> findByCurrency(String currency);
}
