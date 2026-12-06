package com.ovenstead.fx.worker.repository;

import com.ovenstead.fx.worker.domain.CurrencyPair;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CurrencyPairRepository {

    Optional<CurrencyPair> findById(String id);

    CurrencyPair save(CurrencyPair value);

    List<CurrencyPair> findByReference(String reference);
    List<CurrencyPair> findByRiskBand(String riskBand);
    List<CurrencyPair> findByProductCode(String productCode);
    List<CurrencyPair> findByNote(String note);
    List<CurrencyPair> findByStatus(String status);
    List<CurrencyPair> findByAccountId(String accountId);
    List<CurrencyPair> findByCustomerId(String customerId);
    List<CurrencyPair> findByEffectiveDate(LocalDate effectiveDate);
    List<CurrencyPair> findByExternalId(String externalId);
    List<CurrencyPair> findByRegion(String region);
    List<CurrencyPair> findByReasonCode(String reasonCode);
    List<CurrencyPair> findByDueDate(LocalDate dueDate);
    List<CurrencyPair> findByBranchCode(String branchCode);
    List<CurrencyPair> findByChannel(String channel);
    List<CurrencyPair> findByApprovedBy(String approvedBy);
    List<CurrencyPair> findByCurrency(String currency);
    List<CurrencyPair> findByExpiryDate(LocalDate expiryDate);
}
