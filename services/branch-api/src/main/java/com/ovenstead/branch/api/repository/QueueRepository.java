package com.ovenstead.branch.api.repository;

import com.ovenstead.branch.api.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByCustomerId(String customerId);
    List<Queue> findByChannel(String channel);
    List<Queue> findByStatus(String status);
    List<Queue> findByProductCode(String productCode);
    List<Queue> findByAccountId(String accountId);
    List<Queue> findByExternalId(String externalId);
    List<Queue> findByEffectiveDate(LocalDate effectiveDate);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByRegion(String region);
    List<Queue> findByNote(String note);
    List<Queue> findByRiskBand(String riskBand);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByReference(String reference);
    List<Queue> findByBranchCode(String branchCode);
    List<Queue> findByApprovedBy(String approvedBy);
}
