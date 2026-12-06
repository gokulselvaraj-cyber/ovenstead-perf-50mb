package com.ovenstead.pricing.jobs.repository;

import com.ovenstead.pricing.jobs.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByNote(String note);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByRegion(String region);
}
