package com.ovenstead.collections.store2.repository;

import com.ovenstead.collections.store2.domain.Arrear;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrearRepository {

    Optional<Arrear> findById(String id);

    Arrear save(Arrear value);

    List<Arrear> findByChannel(String channel);
    List<Arrear> findByReasonCode(String reasonCode);
    List<Arrear> findByExpiryDate(LocalDate expiryDate);
    List<Arrear> findByRiskBand(String riskBand);
    List<Arrear> findByProductCode(String productCode);
    List<Arrear> findByReference(String reference);
    List<Arrear> findByStatus(String status);
    List<Arrear> findByExternalId(String externalId);
    List<Arrear> findByRegion(String region);
    List<Arrear> findByBranchCode(String branchCode);
    List<Arrear> findByApprovedBy(String approvedBy);
    List<Arrear> findByCurrency(String currency);
    List<Arrear> findByEffectiveDate(LocalDate effectiveDate);
    List<Arrear> findByCustomerId(String customerId);
    List<Arrear> findByDueDate(LocalDate dueDate);
    List<Arrear> findByAccountId(String accountId);
    List<Arrear> findByNote(String note);
}
