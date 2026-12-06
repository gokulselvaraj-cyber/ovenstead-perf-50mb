package com.ovenstead.treasury.events2.repository;

import com.ovenstead.treasury.events2.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByExternalId(String externalId);
    List<Placement> findByStatus(String status);
    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByReference(String reference);
    List<Placement> findByRegion(String region);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByChannel(String channel);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByNote(String note);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
    List<Placement> findByReasonCode(String reasonCode);
}
