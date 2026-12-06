package com.ovenstead.fx.worker3.repository;

import com.ovenstead.fx.worker3.domain.FxQuote;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxQuoteRepository {

    Optional<FxQuote> findById(String id);

    FxQuote save(FxQuote value);

    List<FxQuote> findByReference(String reference);
    List<FxQuote> findByChannel(String channel);
    List<FxQuote> findByReasonCode(String reasonCode);
    List<FxQuote> findByStatus(String status);
    List<FxQuote> findByCustomerId(String customerId);
    List<FxQuote> findByRegion(String region);
    List<FxQuote> findByNote(String note);
    List<FxQuote> findByExternalId(String externalId);
    List<FxQuote> findByBranchCode(String branchCode);
    List<FxQuote> findByCurrency(String currency);
    List<FxQuote> findByRiskBand(String riskBand);
    List<FxQuote> findByApprovedBy(String approvedBy);
    List<FxQuote> findByEffectiveDate(LocalDate effectiveDate);
    List<FxQuote> findByProductCode(String productCode);
    List<FxQuote> findByExpiryDate(LocalDate expiryDate);
    List<FxQuote> findByAccountId(String accountId);
    List<FxQuote> findByDueDate(LocalDate dueDate);
}
