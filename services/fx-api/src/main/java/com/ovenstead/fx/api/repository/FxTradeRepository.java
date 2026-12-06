package com.ovenstead.fx.api.repository;

import com.ovenstead.fx.api.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByDueDate(LocalDate dueDate);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
}
