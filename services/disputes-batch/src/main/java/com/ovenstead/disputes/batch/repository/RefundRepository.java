package com.ovenstead.disputes.batch.repository;

import com.ovenstead.disputes.batch.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByProductCode(String productCode);
    List<Refund> findByReference(String reference);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByStatus(String status);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByChannel(String channel);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByNote(String note);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByRegion(String region);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByDueDate(LocalDate dueDate);
}
