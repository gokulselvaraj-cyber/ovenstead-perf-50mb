package com.ovenstead.payroll.ops.repository;

import com.ovenstead.payroll.ops.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByChannel(String channel);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByNote(String note);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByStatus(String status);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByProductCode(String productCode);
}
