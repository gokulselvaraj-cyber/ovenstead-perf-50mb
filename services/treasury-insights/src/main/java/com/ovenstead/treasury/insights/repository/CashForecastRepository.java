package com.ovenstead.treasury.insights.repository;

import com.ovenstead.treasury.insights.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByDueDate(LocalDate dueDate);
}
