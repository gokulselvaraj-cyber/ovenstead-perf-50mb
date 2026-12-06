package com.ovenstead.fx.rules3.repository;

import com.ovenstead.fx.rules3.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByDueDate(LocalDate dueDate);
}
