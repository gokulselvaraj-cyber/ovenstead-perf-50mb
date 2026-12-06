package com.ovenstead.documents.core2.repository;

import com.ovenstead.documents.core2.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByExternalId(String externalId);
}
