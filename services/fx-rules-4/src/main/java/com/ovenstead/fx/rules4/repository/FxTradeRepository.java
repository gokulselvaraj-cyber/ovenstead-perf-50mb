package com.ovenstead.fx.rules4.repository;

import com.ovenstead.fx.rules4.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByDueDate(LocalDate dueDate);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByApprovedBy(String approvedBy);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
}
