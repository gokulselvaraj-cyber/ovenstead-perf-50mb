package com.ovenstead.treasury.gateway.repository;

import com.ovenstead.treasury.gateway.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByProductCode(String productCode);
    List<LiquidityPosition> findByBranchCode(String branchCode);
    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByExpiryDate(LocalDate expiryDate);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByCurrency(String currency);
    List<LiquidityPosition> findByReasonCode(String reasonCode);
    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByApprovedBy(String approvedBy);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByStatus(String status);
    List<LiquidityPosition> findByReference(String reference);
    List<LiquidityPosition> findByAccountId(String accountId);
    List<LiquidityPosition> findByRegion(String region);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByExternalId(String externalId);
}
