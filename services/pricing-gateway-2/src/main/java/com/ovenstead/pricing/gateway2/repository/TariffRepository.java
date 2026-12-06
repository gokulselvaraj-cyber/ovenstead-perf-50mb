package com.ovenstead.pricing.gateway2.repository;

import com.ovenstead.pricing.gateway2.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByRegion(String region);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByNote(String note);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
}
