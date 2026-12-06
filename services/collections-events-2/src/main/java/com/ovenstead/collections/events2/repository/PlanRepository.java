package com.ovenstead.collections.events2.repository;

import com.ovenstead.collections.events2.domain.Plan;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    Optional<Plan> findById(String id);

    Plan save(Plan value);

    List<Plan> findByExpiryDate(LocalDate expiryDate);
    List<Plan> findByAccountId(String accountId);
    List<Plan> findByRegion(String region);
    List<Plan> findByChannel(String channel);
    List<Plan> findByCurrency(String currency);
    List<Plan> findByProductCode(String productCode);
    List<Plan> findByDueDate(LocalDate dueDate);
    List<Plan> findByBranchCode(String branchCode);
    List<Plan> findByReference(String reference);
    List<Plan> findByNote(String note);
    List<Plan> findByReasonCode(String reasonCode);
    List<Plan> findByRiskBand(String riskBand);
    List<Plan> findByCustomerId(String customerId);
    List<Plan> findByApprovedBy(String approvedBy);
    List<Plan> findByExternalId(String externalId);
    List<Plan> findByEffectiveDate(LocalDate effectiveDate);
    List<Plan> findByStatus(String status);
}
