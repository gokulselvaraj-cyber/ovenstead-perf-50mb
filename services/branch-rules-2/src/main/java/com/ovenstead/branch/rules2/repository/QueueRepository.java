package com.ovenstead.branch.rules2.repository;

import com.ovenstead.branch.rules2.domain.Queue;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface QueueRepository {

    Optional<Queue> findById(String id);

    Queue save(Queue value);

    List<Queue> findByReasonCode(String reasonCode);
    List<Queue> findByRiskBand(String riskBand);
    List<Queue> findByExpiryDate(LocalDate expiryDate);
    List<Queue> findByAccountId(String accountId);
    List<Queue> findByEffectiveDate(LocalDate effectiveDate);
    List<Queue> findByDueDate(LocalDate dueDate);
    List<Queue> findByBranchCode(String branchCode);
    List<Queue> findByCurrency(String currency);
    List<Queue> findByCustomerId(String customerId);
    List<Queue> findByNote(String note);
    List<Queue> findByProductCode(String productCode);
    List<Queue> findByChannel(String channel);
    List<Queue> findByRegion(String region);
    List<Queue> findByExternalId(String externalId);
    List<Queue> findByStatus(String status);
    List<Queue> findByReference(String reference);
    List<Queue> findByApprovedBy(String approvedBy);
}
