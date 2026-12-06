package com.ovenstead.cards.adapter2.repository;

import com.ovenstead.cards.adapter2.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByReasonCode(String reasonCode);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByStatus(String status);
    List<Settlement> findByExternalId(String externalId);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByAccountId(String accountId);
    List<Settlement> findByReference(String reference);
    List<Settlement> findByCurrency(String currency);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByProductCode(String productCode);
    List<Settlement> findByNote(String note);
    List<Settlement> findByChannel(String channel);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByApprovedBy(String approvedBy);
}
