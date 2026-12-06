package com.ovenstead.lending.admin.repository;

import com.ovenstead.lending.admin.domain.Collateral;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CollateralRepository {

    Optional<Collateral> findById(String id);

    Collateral save(Collateral value);

    List<Collateral> findByCustomerId(String customerId);
    List<Collateral> findByReference(String reference);
    List<Collateral> findByDueDate(LocalDate dueDate);
    List<Collateral> findByRiskBand(String riskBand);
    List<Collateral> findByBranchCode(String branchCode);
    List<Collateral> findByStatus(String status);
    List<Collateral> findByRegion(String region);
    List<Collateral> findByExpiryDate(LocalDate expiryDate);
    List<Collateral> findByExternalId(String externalId);
    List<Collateral> findByChannel(String channel);
    List<Collateral> findByCurrency(String currency);
    List<Collateral> findByAccountId(String accountId);
    List<Collateral> findByReasonCode(String reasonCode);
    List<Collateral> findByEffectiveDate(LocalDate effectiveDate);
    List<Collateral> findByApprovedBy(String approvedBy);
    List<Collateral> findByNote(String note);
    List<Collateral> findByProductCode(String productCode);
}
