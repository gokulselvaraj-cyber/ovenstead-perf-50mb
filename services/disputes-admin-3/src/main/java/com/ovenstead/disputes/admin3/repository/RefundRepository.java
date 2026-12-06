package com.ovenstead.disputes.admin3.repository;

import com.ovenstead.disputes.admin3.domain.Refund;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RefundRepository {

    Optional<Refund> findById(String id);

    Refund save(Refund value);

    List<Refund> findByExternalId(String externalId);
    List<Refund> findByCurrency(String currency);
    List<Refund> findByBranchCode(String branchCode);
    List<Refund> findByReasonCode(String reasonCode);
    List<Refund> findByEffectiveDate(LocalDate effectiveDate);
    List<Refund> findByRegion(String region);
    List<Refund> findByReference(String reference);
    List<Refund> findByChannel(String channel);
    List<Refund> findByNote(String note);
    List<Refund> findByDueDate(LocalDate dueDate);
    List<Refund> findByCustomerId(String customerId);
    List<Refund> findByStatus(String status);
    List<Refund> findByProductCode(String productCode);
    List<Refund> findByExpiryDate(LocalDate expiryDate);
    List<Refund> findByApprovedBy(String approvedBy);
    List<Refund> findByAccountId(String accountId);
    List<Refund> findByRiskBand(String riskBand);
}
