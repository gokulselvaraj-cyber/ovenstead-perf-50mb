package com.ovenstead.disputes.sync2.repository;

import com.ovenstead.disputes.sync2.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByStatus(String status);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByReference(String reference);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByNote(String note);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByChannel(String channel);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByRegion(String region);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByCustomerId(String customerId);
}
