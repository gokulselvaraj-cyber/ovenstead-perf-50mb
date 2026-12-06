package com.ovenstead.treasury.admin.repository;

import com.ovenstead.treasury.admin.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByExternalId(String externalId);
    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByChannel(String channel);
    List<Placement> findByReference(String reference);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByRegion(String region);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByStatus(String status);
    List<Placement> findByNote(String note);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByRiskBand(String riskBand);
}
