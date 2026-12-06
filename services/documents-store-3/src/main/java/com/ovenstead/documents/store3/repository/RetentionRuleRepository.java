package com.ovenstead.documents.store3.repository;

import com.ovenstead.documents.store3.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
}
