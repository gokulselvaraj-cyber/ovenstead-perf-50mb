package com.ovenstead.insurance.worker2.repository;

import com.ovenstead.insurance.worker2.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByCurrency(String currency);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByReference(String reference);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByRegion(String region);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByNote(String note);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByStatus(String status);
    List<Claim> findByChannel(String channel);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByApprovedBy(String approvedBy);
}
