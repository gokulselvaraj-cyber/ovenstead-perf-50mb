package com.ovenstead.collections.sync.repository;

import com.ovenstead.collections.sync.domain.Plan;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    Optional<Plan> findById(String id);

    Plan save(Plan value);

    List<Plan> findByNote(String note);
    List<Plan> findByAccountId(String accountId);
    List<Plan> findByRiskBand(String riskBand);
    List<Plan> findByProductCode(String productCode);
    List<Plan> findByEffectiveDate(LocalDate effectiveDate);
    List<Plan> findByReasonCode(String reasonCode);
    List<Plan> findByExternalId(String externalId);
    List<Plan> findByExpiryDate(LocalDate expiryDate);
    List<Plan> findByReference(String reference);
    List<Plan> findByCustomerId(String customerId);
    List<Plan> findByChannel(String channel);
    List<Plan> findByApprovedBy(String approvedBy);
    List<Plan> findByRegion(String region);
    List<Plan> findByCurrency(String currency);
    List<Plan> findByDueDate(LocalDate dueDate);
    List<Plan> findByBranchCode(String branchCode);
    List<Plan> findByStatus(String status);
}
