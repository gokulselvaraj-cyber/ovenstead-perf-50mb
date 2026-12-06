package com.ovenstead.payroll.api3.repository;

import com.ovenstead.payroll.api3.domain.Deduction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeductionRepository {

    Optional<Deduction> findById(String id);

    Deduction save(Deduction value);

    List<Deduction> findByApprovedBy(String approvedBy);
    List<Deduction> findByBranchCode(String branchCode);
    List<Deduction> findByAccountId(String accountId);
    List<Deduction> findByNote(String note);
    List<Deduction> findByCustomerId(String customerId);
    List<Deduction> findByRegion(String region);
    List<Deduction> findByDueDate(LocalDate dueDate);
    List<Deduction> findByChannel(String channel);
    List<Deduction> findByEffectiveDate(LocalDate effectiveDate);
    List<Deduction> findByReasonCode(String reasonCode);
    List<Deduction> findByExternalId(String externalId);
    List<Deduction> findByReference(String reference);
    List<Deduction> findByExpiryDate(LocalDate expiryDate);
    List<Deduction> findByCurrency(String currency);
    List<Deduction> findByStatus(String status);
    List<Deduction> findByProductCode(String productCode);
    List<Deduction> findByRiskBand(String riskBand);
}
