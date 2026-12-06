package com.ovenstead.fx.rules4.repository;

import com.ovenstead.fx.rules4.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByReasonCode(String reasonCode);
    List<CurrencyPair> findByNote(String note);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
    List<CurrencyPair> findByStatus(String status);
    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByReference(String reference);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByRiskBand(String riskBand);
    List<CurrencyPair> findByExternalId(String externalId);
    List<CurrencyPair> findByRegion(String region);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByAccountId(String accountId);
    List<CurrencyPair> findByExpiryDate(LocalDate expiryDate);
    List<CurrencyPair> findByChannel(String channel);
    List<CurrencyPair> findByProductCode(String productCode);
}
