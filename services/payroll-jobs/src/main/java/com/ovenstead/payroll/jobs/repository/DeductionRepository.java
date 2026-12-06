package com.ovenstead.payroll.jobs.repository;

import com.ovenstead.payroll.jobs.domain.Deduction;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DeductionRepository {

    Optional<Deduction> findById(String id);

    Deduction save(Deduction value);

    List<Deduction> findByApprovedBy(String approvedBy);
    List<Deduction> findByExpiryDate(LocalDate expiryDate);
    List<Deduction> findByProductCode(String productCode);
    List<Deduction> findByReference(String reference);
    List<Deduction> findByEffectiveDate(LocalDate effectiveDate);
    List<Deduction> findByCurrency(String currency);
    List<Deduction> findByExternalId(String externalId);
    List<Deduction> findByRegion(String region);
    List<Deduction> findByDueDate(LocalDate dueDate);
    List<Deduction> findByRiskBand(String riskBand);
    List<Deduction> findByReasonCode(String reasonCode);
    List<Deduction> findByAccountId(String accountId);
    List<Deduction> findByStatus(String status);
    List<Deduction> findByBranchCode(String branchCode);
    List<Deduction> findByChannel(String channel);
    List<Deduction> findByCustomerId(String customerId);
    List<Deduction> findByNote(String note);
}
