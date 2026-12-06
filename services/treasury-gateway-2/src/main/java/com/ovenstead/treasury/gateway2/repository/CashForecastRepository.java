package com.ovenstead.treasury.gateway2.repository;

import com.ovenstead.treasury.gateway2.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByStatus(String status);
}
