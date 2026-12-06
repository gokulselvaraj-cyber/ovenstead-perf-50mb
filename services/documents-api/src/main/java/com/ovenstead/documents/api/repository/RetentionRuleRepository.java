package com.ovenstead.documents.api.repository;

import com.ovenstead.documents.api.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByRegion(String region);
}
