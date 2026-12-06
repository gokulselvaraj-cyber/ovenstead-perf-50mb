package com.ovenstead.cards.admin3.repository;

import com.ovenstead.cards.admin3.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByNote(String note);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByExternalId(String externalId);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByApprovedBy(String approvedBy);
    List<Settlement> findByReference(String reference);
    List<Settlement> findByCurrency(String currency);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByReasonCode(String reasonCode);
    List<Settlement> findByChannel(String channel);
    List<Settlement> findByProductCode(String productCode);
    List<Settlement> findByAccountId(String accountId);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByStatus(String status);
}
