package com.ovenstead.mortgages.events.repository;

import com.ovenstead.mortgages.events.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByRegion(String region);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByNote(String note);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByProductCode(String productCode);
}
