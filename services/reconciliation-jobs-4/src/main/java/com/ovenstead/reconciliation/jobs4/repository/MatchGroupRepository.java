package com.ovenstead.reconciliation.jobs4.repository;

import com.ovenstead.reconciliation.jobs4.domain.MatchGroup;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MatchGroupRepository {

    Optional<MatchGroup> findById(String id);

    MatchGroup save(MatchGroup value);

    List<MatchGroup> findByAccountId(String accountId);
    List<MatchGroup> findByRiskBand(String riskBand);
    List<MatchGroup> findByCustomerId(String customerId);
    List<MatchGroup> findByReference(String reference);
    List<MatchGroup> findByExternalId(String externalId);
    List<MatchGroup> findByStatus(String status);
    List<MatchGroup> findByExpiryDate(LocalDate expiryDate);
    List<MatchGroup> findByEffectiveDate(LocalDate effectiveDate);
    List<MatchGroup> findByApprovedBy(String approvedBy);
    List<MatchGroup> findByCurrency(String currency);
    List<MatchGroup> findByProductCode(String productCode);
    List<MatchGroup> findByDueDate(LocalDate dueDate);
    List<MatchGroup> findByChannel(String channel);
    List<MatchGroup> findByNote(String note);
    List<MatchGroup> findByRegion(String region);
    List<MatchGroup> findByReasonCode(String reasonCode);
    List<MatchGroup> findByBranchCode(String branchCode);
}
