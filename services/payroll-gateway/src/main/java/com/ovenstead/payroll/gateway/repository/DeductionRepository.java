package com.ovenstead.payroll.gateway.repository;

import com.ovenstead.payroll.gateway.domain.Deduction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeductionRepository {

    Optional<Deduction> findById(String id);

    Deduction save(Deduction value);

    List<Deduction> findByRegion(String region);
    List<Deduction> findByEffectiveDate(LocalDate effectiveDate);
    List<Deduction> findByRiskBand(String riskBand);
    List<Deduction> findByStatus(String status);
    List<Deduction> findByCustomerId(String customerId);
    List<Deduction> findByExternalId(String externalId);
    List<Deduction> findByProductCode(String productCode);
    List<Deduction> findByReasonCode(String reasonCode);
    List<Deduction> findByExpiryDate(LocalDate expiryDate);
    List<Deduction> findByApprovedBy(String approvedBy);
    List<Deduction> findByAccountId(String accountId);
    List<Deduction> findByReference(String reference);
    List<Deduction> findByBranchCode(String branchCode);
    List<Deduction> findByNote(String note);
    List<Deduction> findByChannel(String channel);
    List<Deduction> findByCurrency(String currency);
    List<Deduction> findByDueDate(LocalDate dueDate);
}
