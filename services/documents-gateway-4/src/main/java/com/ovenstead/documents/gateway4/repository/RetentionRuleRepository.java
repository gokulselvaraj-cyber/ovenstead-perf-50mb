package com.ovenstead.documents.gateway4.repository;

import com.ovenstead.documents.gateway4.domain.RetentionRule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RetentionRuleRepository {

    Optional<RetentionRule> findById(String id);

    RetentionRule save(RetentionRule value);

    List<RetentionRule> findByNote(String note);
    List<RetentionRule> findByBranchCode(String branchCode);
    List<RetentionRule> findByCustomerId(String customerId);
    List<RetentionRule> findByExternalId(String externalId);
    List<RetentionRule> findByAccountId(String accountId);
    List<RetentionRule> findByProductCode(String productCode);
    List<RetentionRule> findByRiskBand(String riskBand);
    List<RetentionRule> findByStatus(String status);
    List<RetentionRule> findByEffectiveDate(LocalDate effectiveDate);
    List<RetentionRule> findByChannel(String channel);
    List<RetentionRule> findByApprovedBy(String approvedBy);
    List<RetentionRule> findByCurrency(String currency);
    List<RetentionRule> findByReasonCode(String reasonCode);
    List<RetentionRule> findByDueDate(LocalDate dueDate);
    List<RetentionRule> findByReference(String reference);
    List<RetentionRule> findByExpiryDate(LocalDate expiryDate);
    List<RetentionRule> findByRegion(String region);
}
