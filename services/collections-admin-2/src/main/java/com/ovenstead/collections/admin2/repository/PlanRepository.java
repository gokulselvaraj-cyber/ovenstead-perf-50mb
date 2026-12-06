package com.ovenstead.collections.admin2.repository;

import com.ovenstead.collections.admin2.domain.Plan;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PlanRepository {

    Optional<Plan> findById(String id);

    Plan save(Plan value);

    List<Plan> findByRegion(String region);
    List<Plan> findByExternalId(String externalId);
    List<Plan> findByAccountId(String accountId);
    List<Plan> findByChannel(String channel);
    List<Plan> findByReference(String reference);
    List<Plan> findByCustomerId(String customerId);
    List<Plan> findByProductCode(String productCode);
    List<Plan> findByDueDate(LocalDate dueDate);
    List<Plan> findByExpiryDate(LocalDate expiryDate);
    List<Plan> findByRiskBand(String riskBand);
    List<Plan> findByCurrency(String currency);
    List<Plan> findByReasonCode(String reasonCode);
    List<Plan> findByStatus(String status);
    List<Plan> findByEffectiveDate(LocalDate effectiveDate);
    List<Plan> findByBranchCode(String branchCode);
    List<Plan> findByApprovedBy(String approvedBy);
    List<Plan> findByNote(String note);
}
