package com.ovenstead.lending.adapter3.repository;

import com.ovenstead.lending.adapter3.domain.CreditDecision;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CreditDecisionRepository {

    Optional<CreditDecision> findById(String id);

    CreditDecision save(CreditDecision value);

    List<CreditDecision> findByRegion(String region);
    List<CreditDecision> findByDueDate(LocalDate dueDate);
    List<CreditDecision> findByAccountId(String accountId);
    List<CreditDecision> findByEffectiveDate(LocalDate effectiveDate);
    List<CreditDecision> findByStatus(String status);
    List<CreditDecision> findByChannel(String channel);
    List<CreditDecision> findByExternalId(String externalId);
    List<CreditDecision> findByProductCode(String productCode);
    List<CreditDecision> findByBranchCode(String branchCode);
    List<CreditDecision> findByReasonCode(String reasonCode);
    List<CreditDecision> findByExpiryDate(LocalDate expiryDate);
    List<CreditDecision> findByCurrency(String currency);
    List<CreditDecision> findByNote(String note);
    List<CreditDecision> findByReference(String reference);
    List<CreditDecision> findByRiskBand(String riskBand);
    List<CreditDecision> findByCustomerId(String customerId);
    List<CreditDecision> findByApprovedBy(String approvedBy);
}
