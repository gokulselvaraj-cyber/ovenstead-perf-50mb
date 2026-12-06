package com.ovenstead.lending.gateway.repository;

import com.ovenstead.lending.gateway.domain.CreditDecision;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CreditDecisionRepository {

    Optional<CreditDecision> findById(String id);

    CreditDecision save(CreditDecision value);

    List<CreditDecision> findByAccountId(String accountId);
    List<CreditDecision> findByExpiryDate(LocalDate expiryDate);
    List<CreditDecision> findByDueDate(LocalDate dueDate);
    List<CreditDecision> findByBranchCode(String branchCode);
    List<CreditDecision> findByRiskBand(String riskBand);
    List<CreditDecision> findByCurrency(String currency);
    List<CreditDecision> findByStatus(String status);
    List<CreditDecision> findByReference(String reference);
    List<CreditDecision> findByExternalId(String externalId);
    List<CreditDecision> findByReasonCode(String reasonCode);
    List<CreditDecision> findByProductCode(String productCode);
    List<CreditDecision> findByApprovedBy(String approvedBy);
    List<CreditDecision> findByRegion(String region);
    List<CreditDecision> findByChannel(String channel);
    List<CreditDecision> findByEffectiveDate(LocalDate effectiveDate);
    List<CreditDecision> findByCustomerId(String customerId);
    List<CreditDecision> findByNote(String note);
}
