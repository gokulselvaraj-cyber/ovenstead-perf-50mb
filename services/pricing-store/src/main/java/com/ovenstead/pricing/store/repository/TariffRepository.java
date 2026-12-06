package com.ovenstead.pricing.store.repository;

import com.ovenstead.pricing.store.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByRegion(String region);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByNote(String note);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByCurrency(String currency);
}
