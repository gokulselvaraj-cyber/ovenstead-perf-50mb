package com.ovenstead.cards.insights2.repository;

import com.ovenstead.cards.insights2.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByAccountId(String accountId);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByStatus(String status);
    List<Settlement> findByCurrency(String currency);
    List<Settlement> findByReasonCode(String reasonCode);
    List<Settlement> findByProductCode(String productCode);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByExternalId(String externalId);
    List<Settlement> findByApprovedBy(String approvedBy);
    List<Settlement> findByChannel(String channel);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByNote(String note);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByReference(String reference);
}
