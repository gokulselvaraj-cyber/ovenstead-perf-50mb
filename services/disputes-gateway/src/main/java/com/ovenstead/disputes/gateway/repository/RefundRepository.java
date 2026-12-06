package com.ovenstead.disputes.gateway.repository;

import com.ovenstead.disputes.gateway.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByStatus(String status);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByExternalId(String externalId);
    List<Refund> findByChannel(String channel);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByRegion(String region);
    List<Refund> findByNote(String note);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByReference(String reference);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByRiskBand(String riskBand);
}
