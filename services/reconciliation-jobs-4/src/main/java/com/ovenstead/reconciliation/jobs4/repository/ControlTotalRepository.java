package com.ovenstead.reconciliation.jobs4.repository;

import com.ovenstead.reconciliation.jobs4.domain.ControlTotal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ControlTotalRepository {

    Optional<ControlTotal> findById(String id);

    ControlTotal save(ControlTotal value);

    List<ControlTotal> findByApprovedBy(String approvedBy);
    List<ControlTotal> findByReasonCode(String reasonCode);
    List<ControlTotal> findByProductCode(String productCode);
    List<ControlTotal> findByStatus(String status);
    List<ControlTotal> findByNote(String note);
    List<ControlTotal> findByRiskBand(String riskBand);
    List<ControlTotal> findByAccountId(String accountId);
    List<ControlTotal> findByEffectiveDate(LocalDate effectiveDate);
    List<ControlTotal> findByRegion(String region);
    List<ControlTotal> findByReference(String reference);
    List<ControlTotal> findByCurrency(String currency);
    List<ControlTotal> findByBranchCode(String branchCode);
    List<ControlTotal> findByChannel(String channel);
    List<ControlTotal> findByExpiryDate(LocalDate expiryDate);
    List<ControlTotal> findByExternalId(String externalId);
    List<ControlTotal> findByDueDate(LocalDate dueDate);
    List<ControlTotal> findByCustomerId(String customerId);
}
