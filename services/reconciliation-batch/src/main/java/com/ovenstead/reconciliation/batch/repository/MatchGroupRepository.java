package com.ovenstead.reconciliation.batch.repository;

import com.ovenstead.reconciliation.batch.domain.MatchGroup;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MatchGroupRepository {

    Optional<MatchGroup> findById(String id);

    MatchGroup save(MatchGroup value);

    List<MatchGroup> findByCustomerId(String customerId);
    List<MatchGroup> findByRiskBand(String riskBand);
    List<MatchGroup> findByStatus(String status);
    List<MatchGroup> findByExpiryDate(LocalDate expiryDate);
    List<MatchGroup> findByNote(String note);
    List<MatchGroup> findByReasonCode(String reasonCode);
    List<MatchGroup> findByCurrency(String currency);
    List<MatchGroup> findByBranchCode(String branchCode);
    List<MatchGroup> findByChannel(String channel);
    List<MatchGroup> findByDueDate(LocalDate dueDate);
    List<MatchGroup> findByProductCode(String productCode);
    List<MatchGroup> findByEffectiveDate(LocalDate effectiveDate);
    List<MatchGroup> findByAccountId(String accountId);
    List<MatchGroup> findByApprovedBy(String approvedBy);
    List<MatchGroup> findByRegion(String region);
    List<MatchGroup> findByExternalId(String externalId);
    List<MatchGroup> findByReference(String reference);
}
