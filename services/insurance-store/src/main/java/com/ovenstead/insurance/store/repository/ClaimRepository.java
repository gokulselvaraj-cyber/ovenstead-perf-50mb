package com.ovenstead.insurance.store.repository;

import com.ovenstead.insurance.store.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByCurrency(String currency);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByReference(String reference);
    List<Claim> findByChannel(String channel);
    List<Claim> findByNote(String note);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByRegion(String region);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByStatus(String status);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByReasonCode(String reasonCode);
}
