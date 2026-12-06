package com.ovenstead.insurance.rules.repository;

import com.ovenstead.insurance.rules.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByReference(String reference);
    List<Claim> findByNote(String note);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByStatus(String status);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByChannel(String channel);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByRegion(String region);
}
