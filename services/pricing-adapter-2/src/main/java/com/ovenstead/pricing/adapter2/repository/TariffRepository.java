package com.ovenstead.pricing.adapter2.repository;

import com.ovenstead.pricing.adapter2.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByNote(String note);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByRegion(String region);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
}
