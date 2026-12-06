package com.ovenstead.mortgages.store.repository;

import com.ovenstead.mortgages.store.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByRegion(String region);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByNote(String note);
}
