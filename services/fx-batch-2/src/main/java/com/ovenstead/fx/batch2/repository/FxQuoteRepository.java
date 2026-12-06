package com.ovenstead.fx.batch2.repository;

import com.ovenstead.fx.batch2.domain.FxQuote;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxQuoteRepository {

    Optional<FxQuote> findById(String id);

    FxQuote save(FxQuote value);

    List<FxQuote> findByExternalId(String externalId);
    List<FxQuote> findByProductCode(String productCode);
    List<FxQuote> findByAccountId(String accountId);
    List<FxQuote> findByChannel(String channel);
    List<FxQuote> findByReference(String reference);
    List<FxQuote> findByReasonCode(String reasonCode);
    List<FxQuote> findByBranchCode(String branchCode);
    List<FxQuote> findByRegion(String region);
    List<FxQuote> findByNote(String note);
    List<FxQuote> findByExpiryDate(LocalDate expiryDate);
    List<FxQuote> findByApprovedBy(String approvedBy);
    List<FxQuote> findByCustomerId(String customerId);
    List<FxQuote> findByDueDate(LocalDate dueDate);
    List<FxQuote> findByRiskBand(String riskBand);
    List<FxQuote> findByEffectiveDate(LocalDate effectiveDate);
    List<FxQuote> findByCurrency(String currency);
    List<FxQuote> findByStatus(String status);
}
