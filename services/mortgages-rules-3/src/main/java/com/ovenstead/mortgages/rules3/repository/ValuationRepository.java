package com.ovenstead.mortgages.rules3.repository;

import com.ovenstead.mortgages.rules3.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByRegion(String region);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByNote(String note);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByReasonCode(String reasonCode);
}
