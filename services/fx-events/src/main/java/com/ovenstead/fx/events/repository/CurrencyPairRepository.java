package com.ovenstead.fx.events.repository;

import com.ovenstead.fx.events.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByExternalId(String externalId);
    List<CurrencyPair> findByRegion(String region);
    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
    List<CurrencyPair> findByRiskBand(String riskBand);
    List<CurrencyPair> findByStatus(String status);
    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByNote(String note);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByProductCode(String productCode);
    List<CurrencyPair> findByChannel(String channel);
    List<CurrencyPair> findByExpiryDate(LocalDate expiryDate);
    List<CurrencyPair> findByAccountId(String accountId);
    List<CurrencyPair> findByReference(String reference);
    List<CurrencyPair> findByReasonCode(String reasonCode);
}
