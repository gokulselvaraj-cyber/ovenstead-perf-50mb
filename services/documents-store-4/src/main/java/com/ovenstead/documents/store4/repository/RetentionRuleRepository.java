package com.ovenstead.documents.store4.repository;

import com.ovenstead.documents.store4.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByCustomerId(String customerId);
}
