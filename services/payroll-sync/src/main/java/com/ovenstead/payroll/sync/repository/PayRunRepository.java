package com.ovenstead.payroll.sync.repository;

import com.ovenstead.payroll.sync.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByStatus(String status);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByProductCode(String productCode);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByNote(String note);
}
