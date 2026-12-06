package com.ovenstead.branch.batch2.repository;

import com.ovenstead.branch.batch2.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByRegion(String region);
    List<Queue> findByNote(String note);
    List<Queue> findByCustomerId(String customerId);
    List<Queue> findByRiskBand(String riskBand);
    List<Queue> findByAccountId(String accountId);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByExternalId(String externalId);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByEffectiveDate(LocalDate effectiveDate);
    List<Queue> findByProductCode(String productCode);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByApprovedBy(String approvedBy);
    List<Queue> findByChannel(String channel);
    List<Queue> findByBranchCode(String branchCode);
    List<Queue> findByStatus(String status);
    List<Queue> findByReference(String reference);
}
