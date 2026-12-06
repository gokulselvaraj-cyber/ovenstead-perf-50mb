package com.ovenstead.fx.sync3.repository;

import com.ovenstead.fx.sync3.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByDueDate(LocalDate dueDate);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByProductCode(String productCode);
}
