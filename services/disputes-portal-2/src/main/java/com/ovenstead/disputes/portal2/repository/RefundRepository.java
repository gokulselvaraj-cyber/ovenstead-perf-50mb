package com.ovenstead.disputes.portal2.repository;

import com.ovenstead.disputes.portal2.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByStatus(String status);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByChannel(String channel);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByReference(String reference);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByNote(String note);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByRegion(String region);
    List<Refund> findByRiskBand(String riskBand);
}
