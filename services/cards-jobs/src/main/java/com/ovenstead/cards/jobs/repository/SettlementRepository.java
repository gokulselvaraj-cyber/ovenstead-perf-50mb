package com.ovenstead.cards.jobs.repository;

import com.ovenstead.cards.jobs.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByCurrency(String currency);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByProductCode(String productCode);
    List<Settlement> findByExternalId(String externalId);
    List<Settlement> findByNote(String note);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByChannel(String channel);
    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByAccountId(String accountId);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByApprovedBy(String approvedBy);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByReference(String reference);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByReasonCode(String reasonCode);
    List<Settlement> findByStatus(String status);
}
