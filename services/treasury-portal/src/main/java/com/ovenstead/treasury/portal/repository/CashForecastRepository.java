package com.ovenstead.treasury.portal.repository;

import com.ovenstead.treasury.portal.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByRiskBand(String riskBand);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByStatus(String status);
}
