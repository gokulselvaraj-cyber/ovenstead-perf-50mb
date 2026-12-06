package com.ovenstead.fx.batch2.repository;

import com.ovenstead.fx.batch2.domain.FxTrade;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface FxTradeRepository {

    Optional<FxTrade> findById(String id);

    FxTrade save(FxTrade value);

    List<FxTrade> findByExternalId(String externalId);
    List<FxTrade> findByProductCode(String productCode);
    List<FxTrade> findByRegion(String region);
    List<FxTrade> findByExpiryDate(LocalDate expiryDate);
    List<FxTrade> findByReasonCode(String reasonCode);
    List<FxTrade> findByDueDate(LocalDate dueDate);
    List<FxTrade> findByBranchCode(String branchCode);
    List<FxTrade> findByCurrency(String currency);
    List<FxTrade> findByReference(String reference);
    List<FxTrade> findByCustomerId(String customerId);
    List<FxTrade> findByNote(String note);
    List<FxTrade> findByChannel(String channel);
    List<FxTrade> findByStatus(String status);
    List<FxTrade> findByRiskBand(String riskBand);
    List<FxTrade> findByAccountId(String accountId);
    List<FxTrade> findByEffectiveDate(LocalDate effectiveDate);
    List<FxTrade> findByApprovedBy(String approvedBy);
}
