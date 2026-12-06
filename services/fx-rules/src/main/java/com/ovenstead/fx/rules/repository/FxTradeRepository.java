package com.ovenstead.fx.rules.repository;

import com.ovenstead.fx.rules.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByDueDate(LocalDate dueDate);
}
