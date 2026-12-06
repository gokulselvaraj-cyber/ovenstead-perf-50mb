package com.ovenstead.treasury.gateway2.repository;

import com.ovenstead.treasury.gateway2.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByStatus(String status);
    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByReference(String reference);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByRegion(String region);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByExternalId(String externalId);
    List<Placement> findByChannel(String channel);
    List<Placement> findByNote(String note);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
}
