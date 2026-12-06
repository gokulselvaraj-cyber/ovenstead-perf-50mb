package com.ovenstead.cards.admin.repository;

import com.ovenstead.cards.admin.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByReasonCode(String reasonCode);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByStatus(String status);
    List<Settlement> findByCurrency(String currency);
    List<Settlement> findByProductCode(String productCode);
    List<Settlement> findByChannel(String channel);
    List<Settlement> findByExternalId(String externalId);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByNote(String note);
    List<Settlement> findByAccountId(String accountId);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByReference(String reference);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByApprovedBy(String approvedBy);
}
