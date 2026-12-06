package com.ovenstead.reconciliation.insights2.repository;

import com.ovenstead.reconciliation.insights2.domain.ReconBreak;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ReconBreakRepository {

    Optional<ReconBreak> findById(String id);

    ReconBreak save(ReconBreak value);

    List<ReconBreak> findByDueDate(LocalDate dueDate);
    List<ReconBreak> findByExpiryDate(LocalDate expiryDate);
    List<ReconBreak> findByNote(String note);
    List<ReconBreak> findByAccountId(String accountId);
    List<ReconBreak> findByCustomerId(String customerId);
    List<ReconBreak> findByEffectiveDate(LocalDate effectiveDate);
    List<ReconBreak> findByProductCode(String productCode);
    List<ReconBreak> findByExternalId(String externalId);
    List<ReconBreak> findByReasonCode(String reasonCode);
    List<ReconBreak> findByStatus(String status);
    List<ReconBreak> findByBranchCode(String branchCode);
    List<ReconBreak> findByApprovedBy(String approvedBy);
    List<ReconBreak> findByReference(String reference);
    List<ReconBreak> findByRegion(String region);
    List<ReconBreak> findByChannel(String channel);
    List<ReconBreak> findByCurrency(String currency);
    List<ReconBreak> findByRiskBand(String riskBand);
}
