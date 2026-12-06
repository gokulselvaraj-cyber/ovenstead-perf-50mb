package com.ovenstead.payroll.ops.repository;

import com.ovenstead.payroll.ops.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByBranchCode(String branchCode);
    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByReasonCode(String reasonCode);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
    List<Payslip> findByCustomerId(String customerId);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByNote(String note);
    List<Payslip> findByProductCode(String productCode);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByStatus(String status);
    List<Payslip> findByRegion(String region);
}
