package com.ovenstead.fx.rules2.repository;

import com.ovenstead.fx.rules2.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByAccountId(String accountId);
    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByExpiryDate(LocalDate expiryDate);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByExternalId(String externalId);
    List<CurrencyPair> findByRiskBand(String riskBand);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
    List<CurrencyPair> findByProductCode(String productCode);
    List<CurrencyPair> findByReasonCode(String reasonCode);
    List<CurrencyPair> findByReference(String reference);
    List<CurrencyPair> findByChannel(String channel);
    List<CurrencyPair> findByRegion(String region);
    List<CurrencyPair> findByStatus(String status);
    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByNote(String note);
}
