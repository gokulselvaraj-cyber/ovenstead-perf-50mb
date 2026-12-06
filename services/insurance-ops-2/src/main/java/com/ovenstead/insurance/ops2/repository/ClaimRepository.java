package com.ovenstead.insurance.ops2.repository;

import com.ovenstead.insurance.ops2.domain.Claim;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ClaimRepository {

    Optional<Claim> findById(String id);

    Claim save(Claim value);

    List<Claim> findByStatus(String status);
    List<Claim> findByReference(String reference);
    List<Claim> findByChannel(String channel);
    List<Claim> findByCustomerId(String customerId);
    List<Claim> findByReasonCode(String reasonCode);
    List<Claim> findByEffectiveDate(LocalDate effectiveDate);
    List<Claim> findByProductCode(String productCode);
    List<Claim> findByBranchCode(String branchCode);
    List<Claim> findByRegion(String region);
    List<Claim> findByCurrency(String currency);
    List<Claim> findByNote(String note);
    List<Claim> findByExpiryDate(LocalDate expiryDate);
    List<Claim> findByExternalId(String externalId);
    List<Claim> findByAccountId(String accountId);
    List<Claim> findByApprovedBy(String approvedBy);
    List<Claim> findByDueDate(LocalDate dueDate);
    List<Claim> findByRiskBand(String riskBand);
}
