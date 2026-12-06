package com.ovenstead.lending.adapter3.repository;

import com.ovenstead.lending.adapter3.domain.Collateral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CollateralRepository {

    Optional<Collateral> findById(String id);

    Collateral save(Collateral value);

    List<Collateral> findByAccountId(String accountId);
    List<Collateral> findByReasonCode(String reasonCode);
    List<Collateral> findByReference(String reference);
    List<Collateral> findByCurrency(String currency);
    List<Collateral> findByRegion(String region);
    List<Collateral> findByNote(String note);
    List<Collateral> findByApprovedBy(String approvedBy);
    List<Collateral> findByDueDate(LocalDate dueDate);
    List<Collateral> findByStatus(String status);
    List<Collateral> findByEffectiveDate(LocalDate effectiveDate);
    List<Collateral> findByProductCode(String productCode);
    List<Collateral> findByChannel(String channel);
    List<Collateral> findByExpiryDate(LocalDate expiryDate);
    List<Collateral> findByCustomerId(String customerId);
    List<Collateral> findByBranchCode(String branchCode);
    List<Collateral> findByRiskBand(String riskBand);
    List<Collateral> findByExternalId(String externalId);
}
