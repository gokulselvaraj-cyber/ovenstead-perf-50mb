package com.ovenstead.payroll.api3.repository;

import com.ovenstead.payroll.api3.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByStatus(String status);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
    List<Payslip> findByCustomerId(String customerId);
    List<Payslip> findByRegion(String region);
    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByReasonCode(String reasonCode);
    List<Payslip> findByProductCode(String productCode);
    List<Payslip> findByBranchCode(String branchCode);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByNote(String note);
}
