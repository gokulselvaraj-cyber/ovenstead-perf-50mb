package com.ovenstead.savings.batch.repository;

import com.ovenstead.savings.batch.domain.SavingsGoal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SavingsGoalRepository {

    Optional<SavingsGoal> findById(String id);

    SavingsGoal save(SavingsGoal value);

    List<SavingsGoal> findByNote(String note);
    List<SavingsGoal> findByProductCode(String productCode);
    List<SavingsGoal> findByEffectiveDate(LocalDate effectiveDate);
    List<SavingsGoal> findByExpiryDate(LocalDate expiryDate);
    List<SavingsGoal> findByBranchCode(String branchCode);
    List<SavingsGoal> findByReference(String reference);
    List<SavingsGoal> findByAccountId(String accountId);
    List<SavingsGoal> findByExternalId(String externalId);
    List<SavingsGoal> findByStatus(String status);
    List<SavingsGoal> findByCustomerId(String customerId);
    List<SavingsGoal> findByDueDate(LocalDate dueDate);
    List<SavingsGoal> findByRegion(String region);
    List<SavingsGoal> findByRiskBand(String riskBand);
    List<SavingsGoal> findByChannel(String channel);
    List<SavingsGoal> findByCurrency(String currency);
    List<SavingsGoal> findByApprovedBy(String approvedBy);
    List<SavingsGoal> findByReasonCode(String reasonCode);
}
