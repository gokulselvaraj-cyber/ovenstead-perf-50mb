package com.ovenstead.documents.adapter.repository;

import com.ovenstead.documents.adapter.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByCustomerId(String customerId);
}
