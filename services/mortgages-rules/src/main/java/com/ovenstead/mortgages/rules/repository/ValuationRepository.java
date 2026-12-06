package com.ovenstead.mortgages.rules.repository;

import com.ovenstead.mortgages.rules.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByNote(String note);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByRegion(String region);
}
