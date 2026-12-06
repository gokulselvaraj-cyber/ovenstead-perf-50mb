package com.ovenstead.payroll.admin3.repository;

import com.ovenstead.payroll.admin3.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByNote(String note);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByProductCode(String productCode);
    List<PayRun> findByStatus(String status);
}
