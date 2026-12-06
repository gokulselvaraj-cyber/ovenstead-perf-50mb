package com.ovenstead.payroll.gateway.repository;

import com.ovenstead.payroll.gateway.domain.Payslip;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayslipRepository {

    Optional<Payslip> findById(String id);

    Payslip save(Payslip value);

    List<Payslip> findByProductCode(String productCode);
    List<Payslip> findByEffectiveDate(LocalDate effectiveDate);
    List<Payslip> findByCustomerId(String customerId);
    List<Payslip> findByCurrency(String currency);
    List<Payslip> findByRegion(String region);
    List<Payslip> findByExpiryDate(LocalDate expiryDate);
    List<Payslip> findByChannel(String channel);
    List<Payslip> findByAccountId(String accountId);
    List<Payslip> findByBranchCode(String branchCode);
    List<Payslip> findByRiskBand(String riskBand);
    List<Payslip> findByReference(String reference);
    List<Payslip> findByDueDate(LocalDate dueDate);
    List<Payslip> findByStatus(String status);
    List<Payslip> findByApprovedBy(String approvedBy);
    List<Payslip> findByExternalId(String externalId);
    List<Payslip> findByNote(String note);
    List<Payslip> findByReasonCode(String reasonCode);
}
