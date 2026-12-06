package com.ovenstead.payroll.events3.repository;

import com.ovenstead.payroll.events3.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByNote(String note);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByStatus(String status);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByProductCode(String productCode);
}
