package com.ovenstead.payroll.events3.repository;

import com.ovenstead.payroll.events3.domain.Deduction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeductionRepository {

    Optional<Deduction> findById(String id);

    Deduction save(Deduction value);

    List<Deduction> findByProductCode(String productCode);
    List<Deduction> findByEffectiveDate(LocalDate effectiveDate);
    List<Deduction> findByCustomerId(String customerId);
    List<Deduction> findByChannel(String channel);
    List<Deduction> findByExternalId(String externalId);
    List<Deduction> findByStatus(String status);
    List<Deduction> findByDueDate(LocalDate dueDate);
    List<Deduction> findByNote(String note);
    List<Deduction> findByAccountId(String accountId);
    List<Deduction> findByRegion(String region);
    List<Deduction> findByCurrency(String currency);
    List<Deduction> findByRiskBand(String riskBand);
    List<Deduction> findByApprovedBy(String approvedBy);
    List<Deduction> findByReference(String reference);
    List<Deduction> findByExpiryDate(LocalDate expiryDate);
    List<Deduction> findByBranchCode(String branchCode);
    List<Deduction> findByReasonCode(String reasonCode);
}
