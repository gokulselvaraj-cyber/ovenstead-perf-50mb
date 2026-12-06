package com.ovenstead.onboarding.gateway.repository;

import com.ovenstead.onboarding.gateway.domain.IdentityCheck;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IdentityCheckRepository {

    Optional<IdentityCheck> findById(String id);

    IdentityCheck save(IdentityCheck value);

    List<IdentityCheck> findByNote(String note);
    List<IdentityCheck> findByStatus(String status);
    List<IdentityCheck> findByBranchCode(String branchCode);
    List<IdentityCheck> findByCurrency(String currency);
    List<IdentityCheck> findByReasonCode(String reasonCode);
    List<IdentityCheck> findByDueDate(LocalDate dueDate);
    List<IdentityCheck> findByProductCode(String productCode);
    List<IdentityCheck> findByCustomerId(String customerId);
    List<IdentityCheck> findByChannel(String channel);
    List<IdentityCheck> findByApprovedBy(String approvedBy);
    List<IdentityCheck> findByExpiryDate(LocalDate expiryDate);
    List<IdentityCheck> findByAccountId(String accountId);
    List<IdentityCheck> findByRegion(String region);
    List<IdentityCheck> findByExternalId(String externalId);
    List<IdentityCheck> findByEffectiveDate(LocalDate effectiveDate);
    List<IdentityCheck> findByReference(String reference);
    List<IdentityCheck> findByRiskBand(String riskBand);
}
