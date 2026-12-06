package com.ovenstead.branch.core3.repository;

import com.ovenstead.branch.core3.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByCustomerId(String customerId);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByChannel(String channel);
    List<Queue> findByAccountId(String accountId);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByEffectiveDate(LocalDate effectiveDate);
    List<Queue> findByStatus(String status);
    List<Queue> findByRegion(String region);
    List<Queue> findByApprovedBy(String approvedBy);
    List<Queue> findByReference(String reference);
    List<Queue> findByExternalId(String externalId);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByNote(String note);
    List<Queue> findByProductCode(String productCode);
    List<Queue> findByBranchCode(String branchCode);
    List<Queue> findByRiskBand(String riskBand);
}
