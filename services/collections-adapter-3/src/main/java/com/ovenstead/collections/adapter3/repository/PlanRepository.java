package com.ovenstead.collections.adapter3.repository;

import com.ovenstead.collections.adapter3.domain.Plan;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    Optional<Plan> findById(String id);

    Plan save(Plan value);

    List<Plan> findByReference(String reference);
    List<Plan> findByAccountId(String accountId);
    List<Plan> findByRiskBand(String riskBand);
    List<Plan> findByProductCode(String productCode);
    List<Plan> findByRegion(String region);
    List<Plan> findByCustomerId(String customerId);
    List<Plan> findByStatus(String status);
    List<Plan> findByCurrency(String currency);
    List<Plan> findByBranchCode(String branchCode);
    List<Plan> findByExpiryDate(LocalDate expiryDate);
    List<Plan> findByApprovedBy(String approvedBy);
    List<Plan> findByDueDate(LocalDate dueDate);
    List<Plan> findByEffectiveDate(LocalDate effectiveDate);
    List<Plan> findByChannel(String channel);
    List<Plan> findByExternalId(String externalId);
    List<Plan> findByReasonCode(String reasonCode);
    List<Plan> findByNote(String note);
}
