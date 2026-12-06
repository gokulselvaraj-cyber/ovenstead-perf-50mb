package com.ovenstead.fx.sync.repository;

import com.ovenstead.fx.sync.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByNote(String note);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByDueDate(LocalDate dueDate);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByAccountId(String accountId);
}
