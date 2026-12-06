package com.ovenstead.reconciliation.worker.repository;

import com.ovenstead.reconciliation.worker.domain.MatchGroup;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MatchGroupRepository {

    Optional<MatchGroup> findById(String id);

    MatchGroup save(MatchGroup value);

    List<MatchGroup> findByRiskBand(String riskBand);
    List<MatchGroup> findByReasonCode(String reasonCode);
    List<MatchGroup> findByApprovedBy(String approvedBy);
    List<MatchGroup> findByDueDate(LocalDate dueDate);
    List<MatchGroup> findByExpiryDate(LocalDate expiryDate);
    List<MatchGroup> findByChannel(String channel);
    List<MatchGroup> findByReference(String reference);
    List<MatchGroup> findByEffectiveDate(LocalDate effectiveDate);
    List<MatchGroup> findByRegion(String region);
    List<MatchGroup> findByCustomerId(String customerId);
    List<MatchGroup> findByBranchCode(String branchCode);
    List<MatchGroup> findByCurrency(String currency);
    List<MatchGroup> findByStatus(String status);
    List<MatchGroup> findByAccountId(String accountId);
    List<MatchGroup> findByProductCode(String productCode);
    List<MatchGroup> findByExternalId(String externalId);
    List<MatchGroup> findByNote(String note);
}
