package com.ovenstead.disputes.ops3.repository;

import com.ovenstead.disputes.ops3.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByChannel(String channel);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByStatus(String status);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByRegion(String region);
    List<Refund> findByNote(String note);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByReference(String reference);
}
