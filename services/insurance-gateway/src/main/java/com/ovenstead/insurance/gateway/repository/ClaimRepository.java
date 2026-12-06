package com.ovenstead.insurance.gateway.repository;

import com.ovenstead.insurance.gateway.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByReference(String reference);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByStatus(String status);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByChannel(String channel);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByNote(String note);
    List<Claim> findByRegion(String region);
    List<Claim> findByRiskBand(String riskBand);
}
