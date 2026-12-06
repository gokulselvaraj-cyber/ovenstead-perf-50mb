package com.ovenstead.branch.core.repository;

import com.ovenstead.branch.core.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByBranchCode(String branchCode);
    List<Queue> findByRegion(String region);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByAccountId(String accountId);
    List<Queue> findByNote(String note);
    List<Queue> findByApprovedBy(String approvedBy);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByChannel(String channel);
    List<Queue> findByStatus(String status);
    List<Queue> findByReference(String reference);
    List<Queue> findByCustomerId(String customerId);
    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByProductCode(String productCode);
    List<Queue> findByExternalId(String externalId);
    List<Queue> findByRiskBand(String riskBand);
    List<Queue> findByEffectiveDate(LocalDate effectiveDate);
}
