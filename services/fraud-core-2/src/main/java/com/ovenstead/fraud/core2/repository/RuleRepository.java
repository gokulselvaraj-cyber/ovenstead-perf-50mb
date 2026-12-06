package com.ovenstead.fraud.core2.repository;

import com.ovenstead.fraud.core2.domain.Rule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RuleRepository {

    Optional<Rule> findById(String id);

    Rule save(Rule value);

    List<Rule> findByBranchCode(String branchCode);
    List<Rule> findByExpiryDate(LocalDate expiryDate);
    List<Rule> findByCustomerId(String customerId);
    List<Rule> findByNote(String note);
    List<Rule> findByReasonCode(String reasonCode);
    List<Rule> findByRegion(String region);
    List<Rule> findByCurrency(String currency);
    List<Rule> findByProductCode(String productCode);
    List<Rule> findByDueDate(LocalDate dueDate);
    List<Rule> findByReference(String reference);
    List<Rule> findByAccountId(String accountId);
    List<Rule> findByChannel(String channel);
    List<Rule> findByExternalId(String externalId);
    List<Rule> findByEffectiveDate(LocalDate effectiveDate);
    List<Rule> findByStatus(String status);
    List<Rule> findByRiskBand(String riskBand);
    List<Rule> findByApprovedBy(String approvedBy);
}
