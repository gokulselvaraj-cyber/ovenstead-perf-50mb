package com.ovenstead.fx.worker2.repository;

import com.ovenstead.fx.worker2.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByChannel(String channel);
    List<CurrencyPair> findByReasonCode(String reasonCode);
    List<CurrencyPair> findByProductCode(String productCode);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByStatus(String status);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByReference(String reference);
    List<CurrencyPair> findByNote(String note);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
    List<CurrencyPair> findByExpiryDate(LocalDate expiryDate);
    List<CurrencyPair> findByExternalId(String externalId);
    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByRegion(String region);
    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByAccountId(String accountId);
    List<CurrencyPair> findByRiskBand(String riskBand);
}
