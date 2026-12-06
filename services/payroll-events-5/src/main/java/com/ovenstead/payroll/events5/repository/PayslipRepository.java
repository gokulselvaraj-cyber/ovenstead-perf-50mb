package com.ovenstead.payroll.events5.repository;

import com.ovenstead.payroll.events5.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByReasonCode(String reasonCode);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByProductCode(String productCode);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByRegion(String region);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByBranchCode(String branchCode);
    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByCustomerId(String customerId);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByStatus(String status);
    List<Payslip> findByNote(String note);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
}
