package com.ovenstead.insurance.insights.repository;

import com.ovenstead.insurance.insights.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByReference(String reference);
    List<Claim> findByRegion(String region);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByNote(String note);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByStatus(String status);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByChannel(String channel);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByDueDate(LocalDate dueDate);
}
