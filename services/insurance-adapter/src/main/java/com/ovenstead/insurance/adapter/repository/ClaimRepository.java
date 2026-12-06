package com.ovenstead.insurance.adapter.repository;

import com.ovenstead.insurance.adapter.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByChannel(String channel);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByRegion(String region);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByStatus(String status);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByReference(String reference);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByNote(String note);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByCurrency(String currency);
}
