package com.ovenstead.reconciliation.batch.repository;

import com.ovenstead.reconciliation.batch.domain.Adjustment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AdjustmentRepository {

    Optional<Adjustment> findById(String id);

    Adjustment save(Adjustment value);

    List<Adjustment> findByExpiryDate(LocalDate expiryDate);
    List<Adjustment> findByApprovedBy(String approvedBy);
    List<Adjustment> findByAccountId(String accountId);
    List<Adjustment> findByBranchCode(String branchCode);
    List<Adjustment> findByChannel(String channel);
    List<Adjustment> findByReasonCode(String reasonCode);
    List<Adjustment> findByNote(String note);
    List<Adjustment> findByProductCode(String productCode);
    List<Adjustment> findByRiskBand(String riskBand);
    List<Adjustment> findByRegion(String region);
    List<Adjustment> findByReference(String reference);
    List<Adjustment> findByExternalId(String externalId);
    List<Adjustment> findByEffectiveDate(LocalDate effectiveDate);
    List<Adjustment> findByDueDate(LocalDate dueDate);
    List<Adjustment> findByCurrency(String currency);
    List<Adjustment> findByCustomerId(String customerId);
    List<Adjustment> findByStatus(String status);
}
