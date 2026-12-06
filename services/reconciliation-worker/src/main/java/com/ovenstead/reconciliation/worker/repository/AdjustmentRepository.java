package com.ovenstead.reconciliation.worker.repository;

import com.ovenstead.reconciliation.worker.domain.Adjustment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AdjustmentRepository {

    Optional<Adjustment> findById(String id);

    Adjustment save(Adjustment value);

    List<Adjustment> findByRiskBand(String riskBand);
    List<Adjustment> findByProductCode(String productCode);
    List<Adjustment> findByCurrency(String currency);
    List<Adjustment> findByDueDate(LocalDate dueDate);
    List<Adjustment> findByExpiryDate(LocalDate expiryDate);
    List<Adjustment> findByReasonCode(String reasonCode);
    List<Adjustment> findByCustomerId(String customerId);
    List<Adjustment> findByApprovedBy(String approvedBy);
    List<Adjustment> findByReference(String reference);
    List<Adjustment> findByStatus(String status);
    List<Adjustment> findByEffectiveDate(LocalDate effectiveDate);
    List<Adjustment> findByAccountId(String accountId);
    List<Adjustment> findByChannel(String channel);
    List<Adjustment> findByNote(String note);
    List<Adjustment> findByExternalId(String externalId);
    List<Adjustment> findByRegion(String region);
    List<Adjustment> findByBranchCode(String branchCode);
}
