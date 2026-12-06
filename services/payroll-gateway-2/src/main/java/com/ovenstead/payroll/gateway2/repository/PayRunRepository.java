package com.ovenstead.payroll.gateway2.repository;

import com.ovenstead.payroll.gateway2.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByStatus(String status);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByNote(String note);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByProductCode(String productCode);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByReference(String reference);
}
