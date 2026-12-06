package com.ovenstead.fx.events.repository;

import com.ovenstead.fx.events.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByDueDate(LocalDate dueDate);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
}
