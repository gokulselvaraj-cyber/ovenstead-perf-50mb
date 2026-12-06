package com.ovenstead.mortgages.rules2.repository;

import com.ovenstead.mortgages.rules2.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByStatus(String status);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByNote(String note);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByRegion(String region);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
}
