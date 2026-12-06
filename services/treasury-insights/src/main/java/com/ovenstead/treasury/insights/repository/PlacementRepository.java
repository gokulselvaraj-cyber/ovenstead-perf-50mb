package com.ovenstead.treasury.insights.repository;

import com.ovenstead.treasury.insights.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByChannel(String channel);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByRegion(String region);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
    List<Placement> findByExternalId(String externalId);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByReference(String reference);
    List<Placement> findByNote(String note);
    List<Placement> findByStatus(String status);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
}
