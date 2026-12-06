package com.ovenstead.treasury.events.repository;

import com.ovenstead.treasury.events.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByExpiryDate(LocalDate expiryDate);
    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByExternalId(String externalId);
    List<LiquidityPosition> findByAccountId(String accountId);
    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByStatus(String status);
    List<LiquidityPosition> findByBranchCode(String branchCode);
    List<LiquidityPosition> findByReference(String reference);
    List<LiquidityPosition> findByRegion(String region);
    List<LiquidityPosition> findByReasonCode(String reasonCode);
    List<LiquidityPosition> findByApprovedBy(String approvedBy);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByCurrency(String currency);
    List<LiquidityPosition> findByProductCode(String productCode);
}
