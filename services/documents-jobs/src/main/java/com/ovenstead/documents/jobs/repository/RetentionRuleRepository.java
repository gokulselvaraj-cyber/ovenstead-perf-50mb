package com.ovenstead.documents.jobs.repository;

import com.ovenstead.documents.jobs.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByRegion(String region);
}
