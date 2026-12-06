package com.ovenstead.treasury.portal.repository;

import com.ovenstead.treasury.portal.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByApprovedBy(String approvedBy);
    List<LiquidityPosition> findByExternalId(String externalId);
    List<LiquidityPosition> findByProductCode(String productCode);
    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByBranchCode(String branchCode);
    List<LiquidityPosition> findByCurrency(String currency);
    List<LiquidityPosition> findByExpiryDate(LocalDate expiryDate);
    List<LiquidityPosition> findByReasonCode(String reasonCode);
    List<LiquidityPosition> findByRegion(String region);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByAccountId(String accountId);
    List<LiquidityPosition> findByStatus(String status);
    List<LiquidityPosition> findByReference(String reference);
}
