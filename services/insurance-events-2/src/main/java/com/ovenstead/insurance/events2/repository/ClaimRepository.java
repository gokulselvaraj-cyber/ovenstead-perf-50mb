package com.ovenstead.insurance.events2.repository;

import com.ovenstead.insurance.events2.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByCurrency(String currency);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByReference(String reference);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByRegion(String region);
    List<Claim> findByChannel(String channel);
    List<Claim> findByNote(String note);
    List<Claim> findByRiskBand(String riskBand);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByStatus(String status);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByProductCode(String productCode);
}
