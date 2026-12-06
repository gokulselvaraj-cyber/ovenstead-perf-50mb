package com.ovenstead.treasury.gateway3.repository;

import com.ovenstead.treasury.gateway3.domain.LiquidityPosition;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LiquidityPositionRepository {

    Optional<LiquidityPosition> findById(String id);

    LiquidityPosition save(LiquidityPosition value);

    List<LiquidityPosition> findByDueDate(LocalDate dueDate);
    List<LiquidityPosition> findByReasonCode(String reasonCode);
    List<LiquidityPosition> findByStatus(String status);
    List<LiquidityPosition> findByRegion(String region);
    List<LiquidityPosition> findByExpiryDate(LocalDate expiryDate);
    List<LiquidityPosition> findByChannel(String channel);
    List<LiquidityPosition> findByExternalId(String externalId);
    List<LiquidityPosition> findByAccountId(String accountId);
    List<LiquidityPosition> findByApprovedBy(String approvedBy);
    List<LiquidityPosition> findByReference(String reference);
    List<LiquidityPosition> findByRiskBand(String riskBand);
    List<LiquidityPosition> findByCustomerId(String customerId);
    List<LiquidityPosition> findByCurrency(String currency);
    List<LiquidityPosition> findByProductCode(String productCode);
    List<LiquidityPosition> findByNote(String note);
    List<LiquidityPosition> findByEffectiveDate(LocalDate effectiveDate);
    List<LiquidityPosition> findByBranchCode(String branchCode);
}
