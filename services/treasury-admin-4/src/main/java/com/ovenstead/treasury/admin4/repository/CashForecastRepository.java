package com.ovenstead.treasury.admin4.repository;

import com.ovenstead.treasury.admin4.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
}
