package com.ovenstead.treasury.gateway3.repository;

import com.ovenstead.treasury.gateway3.domain.CashForecast;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashForecastRepository {

    Optional<CashForecast> findById(String id);

    CashForecast save(CashForecast value);

    List<CashForecast> findByBranchCode(String branchCode);
    List<CashForecast> findByCustomerId(String customerId);
    List<CashForecast> findByStatus(String status);
    List<CashForecast> findByRegion(String region);
    List<CashForecast> findByEffectiveDate(LocalDate effectiveDate);
    List<CashForecast> findByApprovedBy(String approvedBy);
    List<CashForecast> findByExternalId(String externalId);
    List<CashForecast> findByProductCode(String productCode);
    List<CashForecast> findByChannel(String channel);
    List<CashForecast> findByCurrency(String currency);
    List<CashForecast> findByExpiryDate(LocalDate expiryDate);
    List<CashForecast> findByReasonCode(String reasonCode);
    List<CashForecast> findByNote(String note);
    List<CashForecast> findByDueDate(LocalDate dueDate);
    List<CashForecast> findByAccountId(String accountId);
    List<CashForecast> findByReference(String reference);
    List<CashForecast> findByRiskBand(String riskBand);
}
