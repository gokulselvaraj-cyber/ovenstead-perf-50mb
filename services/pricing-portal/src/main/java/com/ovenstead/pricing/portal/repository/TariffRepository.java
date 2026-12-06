package com.ovenstead.pricing.portal.repository;

import com.ovenstead.pricing.portal.domain.Tariff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TariffRepository {

    Optional<Tariff> findById(String id);

    Tariff save(Tariff value);

    List<Tariff> findByReference(String reference);
    List<Tariff> findByDueDate(LocalDate dueDate);
    List<Tariff> findByAccountId(String accountId);
    List<Tariff> findByEffectiveDate(LocalDate effectiveDate);
    List<Tariff> findByReasonCode(String reasonCode);
    List<Tariff> findByRiskBand(String riskBand);
    List<Tariff> findByStatus(String status);
    List<Tariff> findByRegion(String region);
    List<Tariff> findByNote(String note);
    List<Tariff> findByCustomerId(String customerId);
    List<Tariff> findByProductCode(String productCode);
    List<Tariff> findByCurrency(String currency);
    List<Tariff> findByBranchCode(String branchCode);
    List<Tariff> findByExpiryDate(LocalDate expiryDate);
    List<Tariff> findByApprovedBy(String approvedBy);
    List<Tariff> findByExternalId(String externalId);
    List<Tariff> findByChannel(String channel);
}
