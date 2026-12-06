package com.ovenstead.treasury.admin.repository;

import com.ovenstead.treasury.admin.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByCustomerId(String customerId);
}
