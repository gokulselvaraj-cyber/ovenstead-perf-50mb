package com.ovenstead.pricing.ops.repository;

import com.ovenstead.pricing.ops.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByNote(String note);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByRegion(String region);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByReasonCode(String reasonCode);
}
