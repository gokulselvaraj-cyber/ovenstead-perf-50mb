package com.ovenstead.treasury.portal2.repository;

import com.ovenstead.treasury.portal2.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByStatus(String status);
    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByReference(String reference);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByExpiryDate(LocalDate expiryDate);
    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByBranchCode(String branchCode);
    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByAccountId(String accountId);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByReasonCode(String reasonCode);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByExternalId(String externalId);
    List<LiquidityPosition> findByProductCode(String productCode);
    List<LiquidityPosition> findByApprovedBy(String approvedBy);
    List<LiquidityPosition> findByRegion(String region);
    List<LiquidityPosition> findByCurrency(String currency);
}
