package com.ovenstead.pricing.sync.repository;

import com.ovenstead.pricing.sync.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByRegion(String region);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByNote(String note);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByProductCode(String productCode);
}
