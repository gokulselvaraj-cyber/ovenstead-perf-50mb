package com.ovenstead.documents.worker2.repository;

import com.ovenstead.documents.worker2.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByNote(String note);
}
