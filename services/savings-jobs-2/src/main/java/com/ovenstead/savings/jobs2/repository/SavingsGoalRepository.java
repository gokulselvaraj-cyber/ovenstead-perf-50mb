package com.ovenstead.savings.jobs2.repository;

import com.ovenstead.savings.jobs2.domain.SavingsGoal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SavingsGoalRepository {

    Optional<SavingsGoal> findById(String id);

    SavingsGoal save(SavingsGoal value);

    List<SavingsGoal> findByChannel(String channel);
    List<SavingsGoal> findByApprovedBy(String approvedBy);
    List<SavingsGoal> findByRiskBand(String riskBand);
    List<SavingsGoal> findByReference(String reference);
    List<SavingsGoal> findByProductCode(String productCode);
    List<SavingsGoal> findByDueDate(LocalDate dueDate);
    List<SavingsGoal> findByBranchCode(String branchCode);
    List<SavingsGoal> findByStatus(String status);
    List<SavingsGoal> findByCustomerId(String customerId);
    List<SavingsGoal> findByReasonCode(String reasonCode);
    List<SavingsGoal> findByExpiryDate(LocalDate expiryDate);
    List<SavingsGoal> findByAccountId(String accountId);
    List<SavingsGoal> findByNote(String note);
    List<SavingsGoal> findByExternalId(String externalId);
    List<SavingsGoal> findByCurrency(String currency);
    List<SavingsGoal> findByRegion(String region);
    List<SavingsGoal> findByEffectiveDate(LocalDate effectiveDate);
}
