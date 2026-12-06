package com.ovenstead.reconciliation.insights2.repository;

import com.ovenstead.reconciliation.insights2.domain.Adjustment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AdjustmentRepository {

    Optional<Adjustment> findById(String id);

    Adjustment save(Adjustment value);

    List<Adjustment> findByApprovedBy(String approvedBy);
    List<Adjustment> findByStatus(String status);
    List<Adjustment> findByCustomerId(String customerId);
    List<Adjustment> findByNote(String note);
    List<Adjustment> findByEffectiveDate(LocalDate effectiveDate);
    List<Adjustment> findByBranchCode(String branchCode);
    List<Adjustment> findByChannel(String channel);
    List<Adjustment> findByExternalId(String externalId);
    List<Adjustment> findByCurrency(String currency);
    List<Adjustment> findByExpiryDate(LocalDate expiryDate);
    List<Adjustment> findByRegion(String region);
    List<Adjustment> findByRiskBand(String riskBand);
    List<Adjustment> findByReasonCode(String reasonCode);
    List<Adjustment> findByReference(String reference);
    List<Adjustment> findByAccountId(String accountId);
    List<Adjustment> findByDueDate(LocalDate dueDate);
    List<Adjustment> findByProductCode(String productCode);
}
