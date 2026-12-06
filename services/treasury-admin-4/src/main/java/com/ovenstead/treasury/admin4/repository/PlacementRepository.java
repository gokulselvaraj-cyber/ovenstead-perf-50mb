package com.ovenstead.treasury.admin4.repository;

import com.ovenstead.treasury.admin4.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByProductCode(String productCode);
    List<Placement> findByChannel(String channel);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByRegion(String region);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByExternalId(String externalId);
    List<Placement> findByCustomerId(String customerId);
    List<Placement> findByNote(String note);
    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByStatus(String status);
    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByReference(String reference);
}
