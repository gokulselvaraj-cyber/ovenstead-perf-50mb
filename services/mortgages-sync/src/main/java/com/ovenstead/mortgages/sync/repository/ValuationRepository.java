package com.ovenstead.mortgages.sync.repository;

import com.ovenstead.mortgages.sync.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByNote(String note);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByRegion(String region);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByReasonCode(String reasonCode);
}
