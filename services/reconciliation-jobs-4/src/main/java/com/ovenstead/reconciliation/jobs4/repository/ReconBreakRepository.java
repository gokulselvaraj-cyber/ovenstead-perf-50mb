package com.ovenstead.reconciliation.jobs4.repository;

import com.ovenstead.reconciliation.jobs4.domain.ReconBreak;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReconBreakRepository {

    Optional<ReconBreak> findById(String id);

    ReconBreak save(ReconBreak value);

    List<ReconBreak> findByReference(String reference);
    List<ReconBreak> findByEffectiveDate(LocalDate effectiveDate);
    List<ReconBreak> findByStatus(String status);
    List<ReconBreak> findByRegion(String region);
    List<ReconBreak> findByDueDate(LocalDate dueDate);
    List<ReconBreak> findByRiskBand(String riskBand);
    List<ReconBreak> findByNote(String note);
    List<ReconBreak> findByChannel(String channel);
    List<ReconBreak> findByAccountId(String accountId);
    List<ReconBreak> findByApprovedBy(String approvedBy);
    List<ReconBreak> findByCustomerId(String customerId);
    List<ReconBreak> findByExternalId(String externalId);
    List<ReconBreak> findByProductCode(String productCode);
    List<ReconBreak> findByBranchCode(String branchCode);
    List<ReconBreak> findByCurrency(String currency);
    List<ReconBreak> findByExpiryDate(LocalDate expiryDate);
    List<ReconBreak> findByReasonCode(String reasonCode);
}
