package com.ovenstead.disputes.store.repository;

import com.ovenstead.disputes.store.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByChannel(String channel);
    List<Refund> findByReference(String reference);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByStatus(String status);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByRegion(String region);
    List<Refund> findByNote(String note);
    List<Refund> findByDueDate(LocalDate dueDate);
}
