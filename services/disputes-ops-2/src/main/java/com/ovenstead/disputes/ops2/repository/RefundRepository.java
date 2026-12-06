package com.ovenstead.disputes.ops2.repository;

import com.ovenstead.disputes.ops2.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByExternalId(String externalId);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByNote(String note);
    List<Refund> findByRiskBand(String riskBand);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByReference(String reference);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByStatus(String status);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByChannel(String channel);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByRegion(String region);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
}
