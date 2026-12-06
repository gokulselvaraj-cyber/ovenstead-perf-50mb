package com.ovenstead.treasury.gateway3.repository;

import com.ovenstead.treasury.gateway3.domain.Placement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlacementRepository {

    Optional<Placement> findById(String id);

    Placement save(Placement value);

    List<Placement> findByBranchCode(String branchCode);
    List<Placement> findByProductCode(String productCode);
    List<Placement> findByExternalId(String externalId);
    List<Placement> findByChannel(String channel);
    List<Placement> findByRiskBand(String riskBand);
    List<Placement> findByCurrency(String currency);
    List<Placement> findByStatus(String status);
    List<Placement> findByAccountId(String accountId);
    List<Placement> findByReasonCode(String reasonCode);
    List<Placement> findByDueDate(LocalDate dueDate);
    List<Placement> findByExpiryDate(LocalDate expiryDate);
    List<Placement> findByEffectiveDate(LocalDate effectiveDate);
    List<Placement> findByRegion(String region);
    List<Placement> findByNote(String note);
    List<Placement> findByApprovedBy(String approvedBy);
    List<Placement> findByReference(String reference);
    List<Placement> findByCustomerId(String customerId);
}
