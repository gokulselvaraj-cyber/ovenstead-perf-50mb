package com.ovenstead.treasury.sync.repository;

import com.ovenstead.treasury.sync.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByReference(String reference);
}
