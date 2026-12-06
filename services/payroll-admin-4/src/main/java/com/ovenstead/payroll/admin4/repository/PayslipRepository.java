package com.ovenstead.payroll.admin4.repository;

import com.ovenstead.payroll.admin4.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByBranchCode(String branchCode);
    List<Payslip> findByStatus(String status);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByProductCode(String productCode);
    List<Payslip> findByRegion(String region);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByNote(String note);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByReasonCode(String reasonCode);
    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByCustomerId(String customerId);
}
