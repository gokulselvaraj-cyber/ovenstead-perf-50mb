package com.ovenstead.collections.admin.repository;

import com.ovenstead.collections.admin.domain.Arrear;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrearRepository {

    Optional<Arrear> findById(String id);

    Arrear save(Arrear value);

    List<Arrear> findByChannel(String channel);
    List<Arrear> findByCustomerId(String customerId);
    List<Arrear> findByRiskBand(String riskBand);
    List<Arrear> findByApprovedBy(String approvedBy);
    List<Arrear> findByRegion(String region);
    List<Arrear> findByBranchCode(String branchCode);
    List<Arrear> findByReference(String reference);
    List<Arrear> findByProductCode(String productCode);
    List<Arrear> findByExpiryDate(LocalDate expiryDate);
    List<Arrear> findByStatus(String status);
    List<Arrear> findByAccountId(String accountId);
    List<Arrear> findByExternalId(String externalId);
    List<Arrear> findByNote(String note);
    List<Arrear> findByReasonCode(String reasonCode);
    List<Arrear> findByDueDate(LocalDate dueDate);
    List<Arrear> findByEffectiveDate(LocalDate effectiveDate);
    List<Arrear> findByCurrency(String currency);
}
