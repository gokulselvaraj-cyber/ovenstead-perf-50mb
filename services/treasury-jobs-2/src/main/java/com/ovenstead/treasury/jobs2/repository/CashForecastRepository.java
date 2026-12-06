package com.ovenstead.treasury.jobs2.repository;

import com.ovenstead.treasury.jobs2.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByProductCode(String productCode);
}
