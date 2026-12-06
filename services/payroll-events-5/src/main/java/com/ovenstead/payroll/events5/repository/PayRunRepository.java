package com.ovenstead.payroll.events5.repository;

import com.ovenstead.payroll.events5.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByNote(String note);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByProductCode(String productCode);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByStatus(String status);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByApprovedBy(String approvedBy);
}
