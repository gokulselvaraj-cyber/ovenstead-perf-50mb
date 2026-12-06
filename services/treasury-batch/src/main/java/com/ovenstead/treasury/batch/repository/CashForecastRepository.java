package com.ovenstead.treasury.batch.repository;

import com.ovenstead.treasury.batch.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByNote(String note);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByBranchCode(String branchCode);
}
