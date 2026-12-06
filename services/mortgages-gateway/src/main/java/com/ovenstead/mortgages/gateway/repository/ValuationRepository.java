package com.ovenstead.mortgages.gateway.repository;

import com.ovenstead.mortgages.gateway.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByChannel(String channel);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
    List<Valuation> findByCustomerId(String customerId);
    List<Valuation> findByRegion(String region);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByNote(String note);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
}
