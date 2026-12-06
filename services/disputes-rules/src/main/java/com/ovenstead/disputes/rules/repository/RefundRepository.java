package com.ovenstead.disputes.rules.repository;

import com.ovenstead.disputes.rules.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByChannel(String channel);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByStatus(String status);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByRegion(String region);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByReference(String reference);
    List<Refund> findByNote(String note);
    List<Refund> findByDueDate(LocalDate dueDate);
}
