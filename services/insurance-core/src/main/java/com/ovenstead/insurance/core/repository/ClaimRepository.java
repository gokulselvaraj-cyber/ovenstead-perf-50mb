package com.ovenstead.insurance.core.repository;

import com.ovenstead.insurance.core.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByNote(String note);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByRegion(String region);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByReference(String reference);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByChannel(String channel);
    List<Claim> findByStatus(String status);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByApprovedBy(String approvedBy);
}
