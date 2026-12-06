package com.ovenstead.insurance.api3.repository;

import com.ovenstead.insurance.api3.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByChannel(String channel);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByStatus(String status);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByRegion(String region);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByReference(String reference);
    List<Claim> findByNote(String note);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByBranchCode(String branchCode);
}
