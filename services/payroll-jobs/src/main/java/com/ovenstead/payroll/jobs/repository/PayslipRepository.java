package com.ovenstead.payroll.jobs.repository;

import com.ovenstead.payroll.jobs.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByRegion(String region);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByBranchCode(String branchCode);
    List<Payslip> findByCustomerId(String customerId);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByReasonCode(String reasonCode);
    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByStatus(String status);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
    List<Payslip> findByNote(String note);
    List<Payslip> findByProductCode(String productCode);
}
