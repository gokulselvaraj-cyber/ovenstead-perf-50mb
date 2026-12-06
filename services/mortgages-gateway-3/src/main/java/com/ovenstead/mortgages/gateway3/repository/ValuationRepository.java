package com.ovenstead.mortgages.gateway3.repository;

import com.ovenstead.mortgages.gateway3.domain.Valuation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ValuationRepository {

    Optional<Valuation> findById(String id);

    Valuation save(Valuation value);

    List<Valuation> findByReasonCode(String reasonCode);
    List<Valuation> findByExpiryDate(LocalDate expiryDate);
    List<Valuation> findByNote(String note);
    List<Valuation> findByStatus(String status);
    List<Valuation> findByRiskBand(String riskBand);
    List<Valuation> findByDueDate(LocalDate dueDate);
    List<Valuation> findByApprovedBy(String approvedBy);
    List<Valuation> findByExternalId(String externalId);
    List<Valuation> findByChannel(String channel);
    List<Valuation> findByAccountId(String accountId);
    List<Valuation> findByBranchCode(String branchCode);
    List<Valuation> findByReference(String reference);
    List<Valuation> findByEffectiveDate(LocalDate effectiveDate);
    List<Valuation> findByRegion(String region);
    List<Valuation> findByCurrency(String currency);
    List<Valuation> findByProductCode(String productCode);
    List<Valuation> findByCustomerId(String customerId);
}
