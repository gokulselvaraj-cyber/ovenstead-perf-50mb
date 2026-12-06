package com.ovenstead.treasury.admin3.repository;

import com.ovenstead.treasury.admin3.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByNote(String note);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByBranchCode(String branchCode);
}
