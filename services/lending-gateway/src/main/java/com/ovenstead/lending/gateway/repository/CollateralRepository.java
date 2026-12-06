package com.ovenstead.lending.gateway.repository;

import com.ovenstead.lending.gateway.domain.Collateral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CollateralRepository {

    Optional<Collateral> findById(String id);

    Collateral save(Collateral value);

    List<Collateral> findByProductCode(String productCode);
    List<Collateral> findByApprovedBy(String approvedBy);
    List<Collateral> findByRegion(String region);
    List<Collateral> findByCustomerId(String customerId);
    List<Collateral> findByAccountId(String accountId);
    List<Collateral> findByRiskBand(String riskBand);
    List<Collateral> findByCurrency(String currency);
    List<Collateral> findByExpiryDate(LocalDate expiryDate);
    List<Collateral> findByReasonCode(String reasonCode);
    List<Collateral> findByNote(String note);
    List<Collateral> findByEffectiveDate(LocalDate effectiveDate);
    List<Collateral> findByReference(String reference);
    List<Collateral> findByStatus(String status);
    List<Collateral> findByExternalId(String externalId);
    List<Collateral> findByBranchCode(String branchCode);
    List<Collateral> findByChannel(String channel);
    List<Collateral> findByDueDate(LocalDate dueDate);
}
