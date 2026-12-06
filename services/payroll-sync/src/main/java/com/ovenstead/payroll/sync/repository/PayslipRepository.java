package com.ovenstead.payroll.sync.repository;

import com.ovenstead.payroll.sync.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByCustomerId(String customerId);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByReasonCode(String reasonCode);
    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByRegion(String region);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByStatus(String status);
    List<Payslip> findByProductCode(String productCode);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByNote(String note);
    List<Payslip> findByBranchCode(String branchCode);
}
