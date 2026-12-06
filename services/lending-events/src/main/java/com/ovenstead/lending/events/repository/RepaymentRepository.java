package com.ovenstead.lending.events.repository;

import com.ovenstead.lending.events.domain.Repayment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RepaymentRepository {

    Optional<Repayment> findById(String id);

    Repayment save(Repayment value);

    List<Repayment> findByApprovedBy(String approvedBy);
    List<Repayment> findByRiskBand(String riskBand);
    List<Repayment> findByExternalId(String externalId);
    List<Repayment> findByRegion(String region);
    List<Repayment> findByChannel(String channel);
    List<Repayment> findByDueDate(LocalDate dueDate);
    List<Repayment> findByExpiryDate(LocalDate expiryDate);
    List<Repayment> findByAccountId(String accountId);
    List<Repayment> findByNote(String note);
    List<Repayment> findByReference(String reference);
    List<Repayment> findByCurrency(String currency);
    List<Repayment> findByReasonCode(String reasonCode);
    List<Repayment> findByProductCode(String productCode);
    List<Repayment> findByEffectiveDate(LocalDate effectiveDate);
    List<Repayment> findByBranchCode(String branchCode);
    List<Repayment> findByStatus(String status);
    List<Repayment> findByCustomerId(String customerId);
}
