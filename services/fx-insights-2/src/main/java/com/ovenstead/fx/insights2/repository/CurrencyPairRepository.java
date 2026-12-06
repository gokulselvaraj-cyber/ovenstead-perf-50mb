package com.ovenstead.fx.insights2.repository;

import com.ovenstead.fx.insights2.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByProductCode(String productCode);
    List<CurrencyPair> findByExpiryDate(LocalDate expiryDate);
    List<CurrencyPair> findByChannel(String channel);
    List<CurrencyPair> findByAccountId(String accountId);
    List<CurrencyPair> findByNote(String note);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
    List<CurrencyPair> findByExternalId(String externalId);
    List<CurrencyPair> findByRiskBand(String riskBand);
    List<CurrencyPair> findByStatus(String status);
    List<CurrencyPair> findByReference(String reference);
    List<CurrencyPair> findByReasonCode(String reasonCode);
    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByRegion(String region);
}
