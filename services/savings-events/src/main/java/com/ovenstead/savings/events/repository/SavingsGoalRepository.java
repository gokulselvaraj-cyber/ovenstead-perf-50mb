package com.ovenstead.savings.events.repository;

import com.ovenstead.savings.events.domain.SavingsGoal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SavingsGoalRepository {

    Optional<SavingsGoal> findById(String id);

    SavingsGoal save(SavingsGoal value);

    List<SavingsGoal> findByEffectiveDate(LocalDate effectiveDate);
    List<SavingsGoal> findByNote(String note);
    List<SavingsGoal> findByExternalId(String externalId);
    List<SavingsGoal> findByCurrency(String currency);
    List<SavingsGoal> findByAccountId(String accountId);
    List<SavingsGoal> findByDueDate(LocalDate dueDate);
    List<SavingsGoal> findByChannel(String channel);
    List<SavingsGoal> findByReasonCode(String reasonCode);
    List<SavingsGoal> findByReference(String reference);
    List<SavingsGoal> findByExpiryDate(LocalDate expiryDate);
    List<SavingsGoal> findByStatus(String status);
    List<SavingsGoal> findByRiskBand(String riskBand);
    List<SavingsGoal> findByCustomerId(String customerId);
    List<SavingsGoal> findByBranchCode(String branchCode);
    List<SavingsGoal> findByApprovedBy(String approvedBy);
    List<SavingsGoal> findByRegion(String region);
    List<SavingsGoal> findByProductCode(String productCode);
}
