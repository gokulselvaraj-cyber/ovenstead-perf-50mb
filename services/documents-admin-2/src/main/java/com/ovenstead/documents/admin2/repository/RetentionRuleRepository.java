package com.ovenstead.documents.admin2.repository;

import com.ovenstead.documents.admin2.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByRegion(String region);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByBranchCode(String branchCode);
}
