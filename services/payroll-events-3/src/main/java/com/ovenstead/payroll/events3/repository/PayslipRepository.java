package com.ovenstead.payroll.events3.repository;

import com.ovenstead.payroll.events3.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByNote(String note);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByBranchCode(String branchCode);
    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByCustomerId(String customerId);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
    List<Payslip> findByReasonCode(String reasonCode);
    List<Payslip> findByRegion(String region);
    List<Payslip> findByStatus(String status);
    List<Payslip> findByProductCode(String productCode);
}
