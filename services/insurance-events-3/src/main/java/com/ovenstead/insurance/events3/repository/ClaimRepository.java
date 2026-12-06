package com.ovenstead.insurance.events3.repository;

import com.ovenstead.insurance.events3.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByCurrency(String currency);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByReference(String reference);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByChannel(String channel);
    List<Claim> findByRegion(String region);
    List<Claim> findByStatus(String status);
    List<Claim> findByNote(String note);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByExternalId(String externalId);
}
