package com.ovenstead.pricing.portal3.repository;

import com.ovenstead.pricing.portal3.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByNote(String note);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByReference(String reference);
    List<Tariff> findByChannel(String channel);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByRegion(String region);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByCurrency(String currency);
}
