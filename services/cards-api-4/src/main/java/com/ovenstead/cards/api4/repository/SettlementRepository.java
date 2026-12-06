package com.ovenstead.cards.api4.repository;

import com.ovenstead.cards.api4.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByReasonCode(String reasonCode);
    List<Settlement> findByReference(String reference);
    List<Settlement> findByChannel(String channel);
    List<Settlement> findByStatus(String status);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByProductCode(String productCode);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByCurrency(String currency);
    List<Settlement> findByNote(String note);
    List<Settlement> findByApprovedBy(String approvedBy);
    List<Settlement> findByAccountId(String accountId);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByExternalId(String externalId);
}
