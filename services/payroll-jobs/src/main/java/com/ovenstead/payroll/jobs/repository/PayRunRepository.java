package com.ovenstead.payroll.jobs.repository;

import com.ovenstead.payroll.jobs.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByNote(String note);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByProductCode(String productCode);
    List<PayRun> findByStatus(String status);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
}
