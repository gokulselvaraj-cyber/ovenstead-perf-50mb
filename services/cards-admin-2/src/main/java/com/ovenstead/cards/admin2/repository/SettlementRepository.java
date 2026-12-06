package com.ovenstead.cards.admin2.repository;

import com.ovenstead.cards.admin2.domain.Settlement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SettlementRepository {

    Optional<Settlement> findById(String id);

    Settlement save(Settlement value);

    List<Settlement> findByApprovedBy(String approvedBy);
    List<Settlement> findByReasonCode(String reasonCode);
    List<Settlement> findByRiskBand(String riskBand);
    List<Settlement> findByRegion(String region);
    List<Settlement> findByExternalId(String externalId);
    List<Settlement> findByChannel(String channel);
    List<Settlement> findByCurrency(String currency);
    List<Settlement> findByNote(String note);
    List<Settlement> findByCustomerId(String customerId);
    List<Settlement> findByBranchCode(String branchCode);
    List<Settlement> findByReference(String reference);
    List<Settlement> findByStatus(String status);
    List<Settlement> findByExpiryDate(LocalDate expiryDate);
    List<Settlement> findByEffectiveDate(LocalDate effectiveDate);
    List<Settlement> findByDueDate(LocalDate dueDate);
    List<Settlement> findByAccountId(String accountId);
    List<Settlement> findByProductCode(String productCode);
}
