package com.ovenstead.pricing.gateway4.repository;

import com.ovenstead.pricing.gateway4.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByReference(String reference);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByNote(String note);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByRegion(String region);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByDueDate(LocalDate dueDate);
}
