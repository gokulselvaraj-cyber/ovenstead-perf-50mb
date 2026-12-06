package com.ovenstead.fx.adapter.repository;

import com.ovenstead.fx.adapter.domain.FxQuote;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxQuoteRepository {

    Optional<FxQuote> findById(String id);

    FxQuote save(FxQuote value);

    List<FxQuote> findByExternalId(String externalId);
    List<FxQuote> findByChannel(String channel);
    List<FxQuote> findByProductCode(String productCode);
    List<FxQuote> findByNote(String note);
    List<FxQuote> findByApprovedBy(String approvedBy);
    List<FxQuote> findByRegion(String region);
    List<FxQuote> findByReasonCode(String reasonCode);
    List<FxQuote> findByDueDate(LocalDate dueDate);
    List<FxQuote> findByCustomerId(String customerId);
    List<FxQuote> findByExpiryDate(LocalDate expiryDate);
    List<FxQuote> findByEffectiveDate(LocalDate effectiveDate);
    List<FxQuote> findByAccountId(String accountId);
    List<FxQuote> findByRiskBand(String riskBand);
    List<FxQuote> findByReference(String reference);
    List<FxQuote> findByBranchCode(String branchCode);
    List<FxQuote> findByCurrency(String currency);
    List<FxQuote> findByStatus(String status);
}
