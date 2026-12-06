package com.ovenstead.lending.gateway.repository;

import com.ovenstead.lending.gateway.domain.Repayment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RepaymentRepository {

    Optional<Repayment> findById(String id);

    Repayment save(Repayment value);

    List<Repayment> findByExternalId(String externalId);
    List<Repayment> findByEffectiveDate(LocalDate effectiveDate);
    List<Repayment> findByRiskBand(String riskBand);
    List<Repayment> findByAccountId(String accountId);
    List<Repayment> findByDueDate(LocalDate dueDate);
    List<Repayment> findByRegion(String region);
    List<Repayment> findByProductCode(String productCode);
    List<Repayment> findByReasonCode(String reasonCode);
    List<Repayment> findByNote(String note);
    List<Repayment> findByBranchCode(String branchCode);
    List<Repayment> findByStatus(String status);
    List<Repayment> findByCurrency(String currency);
    List<Repayment> findByExpiryDate(LocalDate expiryDate);
    List<Repayment> findByCustomerId(String customerId);
    List<Repayment> findByReference(String reference);
    List<Repayment> findByApprovedBy(String approvedBy);
    List<Repayment> findByChannel(String channel);
}
