package com.ovenstead.collections.admin.repository;

import com.ovenstead.collections.admin.domain.Plan;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    Optional<Plan> findById(String id);

    Plan save(Plan value);

    List<Plan> findByReasonCode(String reasonCode);
    List<Plan> findByExpiryDate(LocalDate expiryDate);
    List<Plan> findByEffectiveDate(LocalDate effectiveDate);
    List<Plan> findByReference(String reference);
    List<Plan> findByChannel(String channel);
    List<Plan> findByNote(String note);
    List<Plan> findByDueDate(LocalDate dueDate);
    List<Plan> findByCurrency(String currency);
    List<Plan> findByApprovedBy(String approvedBy);
    List<Plan> findByCustomerId(String customerId);
    List<Plan> findByExternalId(String externalId);
    List<Plan> findByAccountId(String accountId);
    List<Plan> findByRiskBand(String riskBand);
    List<Plan> findByBranchCode(String branchCode);
    List<Plan> findByProductCode(String productCode);
    List<Plan> findByStatus(String status);
    List<Plan> findByRegion(String region);
}
