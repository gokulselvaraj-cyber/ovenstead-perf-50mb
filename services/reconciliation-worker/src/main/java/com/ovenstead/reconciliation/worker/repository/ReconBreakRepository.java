package com.ovenstead.reconciliation.worker.repository;

import com.ovenstead.reconciliation.worker.domain.ReconBreak;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReconBreakRepository {

    Optional<ReconBreak> findById(String id);

    ReconBreak save(ReconBreak value);

    List<ReconBreak> findByExpiryDate(LocalDate expiryDate);
    List<ReconBreak> findByReasonCode(String reasonCode);
    List<ReconBreak> findByDueDate(LocalDate dueDate);
    List<ReconBreak> findByRegion(String region);
    List<ReconBreak> findByRiskBand(String riskBand);
    List<ReconBreak> findByStatus(String status);
    List<ReconBreak> findByCustomerId(String customerId);
    List<ReconBreak> findByExternalId(String externalId);
    List<ReconBreak> findByProductCode(String productCode);
    List<ReconBreak> findByEffectiveDate(LocalDate effectiveDate);
    List<ReconBreak> findByReference(String reference);
    List<ReconBreak> findByAccountId(String accountId);
    List<ReconBreak> findByChannel(String channel);
    List<ReconBreak> findByBranchCode(String branchCode);
    List<ReconBreak> findByNote(String note);
    List<ReconBreak> findByApprovedBy(String approvedBy);
    List<ReconBreak> findByCurrency(String currency);
}
