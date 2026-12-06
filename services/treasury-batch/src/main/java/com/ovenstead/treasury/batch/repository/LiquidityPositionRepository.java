package com.ovenstead.treasury.batch.repository;

import com.ovenstead.treasury.batch.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByReasonCode(String reasonCode);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByBranchCode(String branchCode);
    List<LiquidityPosition> findByCurrency(String currency);
    List<LiquidityPosition> findByReference(String reference);
    List<LiquidityPosition> findByStatus(String status);
    List<LiquidityPosition> findByExternalId(String externalId);
    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByApprovedBy(String approvedBy);
    List<LiquidityPosition> findByAccountId(String accountId);
    List<LiquidityPosition> findByRegion(String region);
    List<LiquidityPosition> findByProductCode(String productCode);
    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByExpiryDate(LocalDate expiryDate);
}
