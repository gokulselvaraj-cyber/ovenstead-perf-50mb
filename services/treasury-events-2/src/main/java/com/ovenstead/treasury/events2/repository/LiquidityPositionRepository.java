package com.ovenstead.treasury.events2.repository;

import com.ovenstead.treasury.events2.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByExpiryDate(LocalDate expiryDate);
    List<LiquidityPosition> findByRegion(String region);
    List<LiquidityPosition> findByCurrency(String currency);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByBranchCode(String branchCode);
    List<LiquidityPosition> findByProductCode(String productCode);
    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByStatus(String status);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByExternalId(String externalId);
    List<LiquidityPosition> findByApprovedBy(String approvedBy);
    List<LiquidityPosition> findByAccountId(String accountId);
    List<LiquidityPosition> findByReference(String reference);
    List<LiquidityPosition> findByReasonCode(String reasonCode);
}
