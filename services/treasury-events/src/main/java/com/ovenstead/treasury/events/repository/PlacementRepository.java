package com.ovenstead.treasury.events.repository;

import com.ovenstead.treasury.events.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByRegion(String region);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByStatus(String status);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByReference(String reference);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByNote(String note);
    List<Placement> findByChannel(String channel);
    List<Placement> findByExternalId(String externalId);
}
