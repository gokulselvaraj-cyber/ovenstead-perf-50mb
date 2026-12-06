package com.ovenstead.treasury.sync3.repository;

import com.ovenstead.treasury.sync3.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByReference(String reference);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByRegion(String region);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByExternalId(String externalId);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByChannel(String channel);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByStatus(String status);
    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByNote(String note);
    List<Placement> findByApprovedBy(String approvedBy);
}
