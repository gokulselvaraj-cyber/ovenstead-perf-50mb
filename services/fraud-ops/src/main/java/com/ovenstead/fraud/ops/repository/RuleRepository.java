package com.ovenstead.fraud.ops.repository;

import com.ovenstead.fraud.ops.domain.Rule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RuleRepository {

    Optional<Rule> findById(String id);

    Rule save(Rule value);

    List<Rule> findByEffectiveDate(LocalDate effectiveDate);
    List<Rule> findByExternalId(String externalId);
    List<Rule> findByReference(String reference);
    List<Rule> findByStatus(String status);
    List<Rule> findByChannel(String channel);
    List<Rule> findByAccountId(String accountId);
    List<Rule> findByBranchCode(String branchCode);
    List<Rule> findByExpiryDate(LocalDate expiryDate);
    List<Rule> findByRegion(String region);
    List<Rule> findByCurrency(String currency);
    List<Rule> findByDueDate(LocalDate dueDate);
    List<Rule> findByNote(String note);
    List<Rule> findByRiskBand(String riskBand);
    List<Rule> findByCustomerId(String customerId);
    List<Rule> findByReasonCode(String reasonCode);
    List<Rule> findByProductCode(String productCode);
    List<Rule> findByApprovedBy(String approvedBy);
}
