package com.ovenstead.fx.insights2.repository;

import com.ovenstead.fx.insights2.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByDueDate(LocalDate dueDate);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
}
