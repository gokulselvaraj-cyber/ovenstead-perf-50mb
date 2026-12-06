package com.ovenstead.lending.sync.repository;

import com.ovenstead.lending.sync.domain.CreditDecision;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CreditDecisionRepository {

    Optional<CreditDecision> findById(String id);

    CreditDecision save(CreditDecision value);

    List<CreditDecision> findByChannel(String channel);
    List<CreditDecision> findByReference(String reference);
    List<CreditDecision> findByRegion(String region);
    List<CreditDecision> findByStatus(String status);
    List<CreditDecision> findByExpiryDate(LocalDate expiryDate);
    List<CreditDecision> findByExternalId(String externalId);
    List<CreditDecision> findByNote(String note);
    List<CreditDecision> findByApprovedBy(String approvedBy);
    List<CreditDecision> findByReasonCode(String reasonCode);
    List<CreditDecision> findByCustomerId(String customerId);
    List<CreditDecision> findByProductCode(String productCode);
    List<CreditDecision> findByBranchCode(String branchCode);
    List<CreditDecision> findByAccountId(String accountId);
    List<CreditDecision> findByDueDate(LocalDate dueDate);
    List<CreditDecision> findByRiskBand(String riskBand);
    List<CreditDecision> findByCurrency(String currency);
    List<CreditDecision> findByEffectiveDate(LocalDate effectiveDate);
}
