package com.ovenstead.payroll.api3.repository;

import com.ovenstead.payroll.api3.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByStatus(String status);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByProductCode(String productCode);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByNote(String note);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByExternalId(String externalId);
}
