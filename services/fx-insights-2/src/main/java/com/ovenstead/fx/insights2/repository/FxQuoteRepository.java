package com.ovenstead.fx.insights2.repository;

import com.ovenstead.fx.insights2.domain.FxQuote;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxQuoteRepository {

    Optional<FxQuote> findById(String id);

    FxQuote save(FxQuote value);

    List<FxQuote> findByProductCode(String productCode);
    List<FxQuote> findByDueDate(LocalDate dueDate);
    List<FxQuote> findByBranchCode(String branchCode);
    List<FxQuote> findByCurrency(String currency);
    List<FxQuote> findByChannel(String channel);
    List<FxQuote> findByAccountId(String accountId);
    List<FxQuote> findByRegion(String region);
    List<FxQuote> findByReference(String reference);
    List<FxQuote> findByStatus(String status);
    List<FxQuote> findByEffectiveDate(LocalDate effectiveDate);
    List<FxQuote> findByExpiryDate(LocalDate expiryDate);
    List<FxQuote> findByApprovedBy(String approvedBy);
    List<FxQuote> findByRiskBand(String riskBand);
    List<FxQuote> findByExternalId(String externalId);
    List<FxQuote> findByNote(String note);
    List<FxQuote> findByReasonCode(String reasonCode);
    List<FxQuote> findByCustomerId(String customerId);
}
