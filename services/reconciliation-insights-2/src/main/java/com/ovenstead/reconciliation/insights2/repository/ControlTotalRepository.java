package com.ovenstead.reconciliation.insights2.repository;

import com.ovenstead.reconciliation.insights2.domain.ControlTotal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ControlTotalRepository {

    Optional<ControlTotal> findById(String id);

    ControlTotal save(ControlTotal value);

    List<ControlTotal> findByReference(String reference);
    List<ControlTotal> findByCustomerId(String customerId);
    List<ControlTotal> findByRegion(String region);
    List<ControlTotal> findByCurrency(String currency);
    List<ControlTotal> findByDueDate(LocalDate dueDate);
    List<ControlTotal> findByExternalId(String externalId);
    List<ControlTotal> findByExpiryDate(LocalDate expiryDate);
    List<ControlTotal> findByRiskBand(String riskBand);
    List<ControlTotal> findByReasonCode(String reasonCode);
    List<ControlTotal> findByBranchCode(String branchCode);
    List<ControlTotal> findByEffectiveDate(LocalDate effectiveDate);
    List<ControlTotal> findByStatus(String status);
    List<ControlTotal> findByApprovedBy(String approvedBy);
    List<ControlTotal> findByAccountId(String accountId);
    List<ControlTotal> findByChannel(String channel);
    List<ControlTotal> findByNote(String note);
    List<ControlTotal> findByProductCode(String productCode);
}
