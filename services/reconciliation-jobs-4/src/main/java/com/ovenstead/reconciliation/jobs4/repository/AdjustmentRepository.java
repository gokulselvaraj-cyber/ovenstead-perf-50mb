package com.ovenstead.reconciliation.jobs4.repository;

import com.ovenstead.reconciliation.jobs4.domain.Adjustment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AdjustmentRepository {

    Optional<Adjustment> findById(String id);

    Adjustment save(Adjustment value);

    List<Adjustment> findByRegion(String region);
    List<Adjustment> findByRiskBand(String riskBand);
    List<Adjustment> findByProductCode(String productCode);
    List<Adjustment> findByNote(String note);
    List<Adjustment> findByDueDate(LocalDate dueDate);
    List<Adjustment> findByChannel(String channel);
    List<Adjustment> findByEffectiveDate(LocalDate effectiveDate);
    List<Adjustment> findByCurrency(String currency);
    List<Adjustment> findByAccountId(String accountId);
    List<Adjustment> findByCustomerId(String customerId);
    List<Adjustment> findByExpiryDate(LocalDate expiryDate);
    List<Adjustment> findByApprovedBy(String approvedBy);
    List<Adjustment> findByStatus(String status);
    List<Adjustment> findByReference(String reference);
    List<Adjustment> findByBranchCode(String branchCode);
    List<Adjustment> findByExternalId(String externalId);
    List<Adjustment> findByReasonCode(String reasonCode);
}
