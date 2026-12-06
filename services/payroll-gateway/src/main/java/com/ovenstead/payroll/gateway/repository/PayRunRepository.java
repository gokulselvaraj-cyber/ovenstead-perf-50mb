package com.ovenstead.payroll.gateway.repository;

import com.ovenstead.payroll.gateway.domain.PayRun;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PayRunRepository {

    Optional<PayRun> findById(String id);

    PayRun save(PayRun value);

    List<PayRun> findByExpiryDate(LocalDate expiryDate);
    List<PayRun> findByCurrency(String currency);
    List<PayRun> findByChannel(String channel);
    List<PayRun> findByProductCode(String productCode);
    List<PayRun> findByBranchCode(String branchCode);
    List<PayRun> findByDueDate(LocalDate dueDate);
    List<PayRun> findByRegion(String region);
    List<PayRun> findByAccountId(String accountId);
    List<PayRun> findByReasonCode(String reasonCode);
    List<PayRun> findByExternalId(String externalId);
    List<PayRun> findByNote(String note);
    List<PayRun> findByReference(String reference);
    List<PayRun> findByEffectiveDate(LocalDate effectiveDate);
    List<PayRun> findByApprovedBy(String approvedBy);
    List<PayRun> findByRiskBand(String riskBand);
    List<PayRun> findByCustomerId(String customerId);
    List<PayRun> findByStatus(String status);
}
