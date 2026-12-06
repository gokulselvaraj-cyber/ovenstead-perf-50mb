package com.ovenstead.lending.events.repository;

import com.ovenstead.lending.events.domain.CreditDecision;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CreditDecisionRepository {

    Optional<CreditDecision> findById(String id);

    CreditDecision save(CreditDecision value);

    List<CreditDecision> findByReference(String reference);
    List<CreditDecision> findByRiskBand(String riskBand);
    List<CreditDecision> findByExternalId(String externalId);
    List<CreditDecision> findByEffectiveDate(LocalDate effectiveDate);
    List<CreditDecision> findByApprovedBy(String approvedBy);
    List<CreditDecision> findByCurrency(String currency);
    List<CreditDecision> findByStatus(String status);
    List<CreditDecision> findByAccountId(String accountId);
    List<CreditDecision> findByCustomerId(String customerId);
    List<CreditDecision> findByProductCode(String productCode);
    List<CreditDecision> findByChannel(String channel);
    List<CreditDecision> findByDueDate(LocalDate dueDate);
    List<CreditDecision> findByBranchCode(String branchCode);
    List<CreditDecision> findByReasonCode(String reasonCode);
    List<CreditDecision> findByRegion(String region);
    List<CreditDecision> findByNote(String note);
    List<CreditDecision> findByExpiryDate(LocalDate expiryDate);
}
