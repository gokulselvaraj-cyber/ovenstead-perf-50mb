package com.ovenstead.lending.admin.repository;

import com.ovenstead.lending.admin.domain.Drawdown;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DrawdownRepository {

    Optional<Drawdown> findById(String id);

    Drawdown save(Drawdown value);

    List<Drawdown> findByAccountId(String accountId);
    List<Drawdown> findByDueDate(LocalDate dueDate);
    List<Drawdown> findByCustomerId(String customerId);
    List<Drawdown> findByCurrency(String currency);
    List<Drawdown> findByStatus(String status);
    List<Drawdown> findByEffectiveDate(LocalDate effectiveDate);
    List<Drawdown> findByProductCode(String productCode);
    List<Drawdown> findByNote(String note);
    List<Drawdown> findByBranchCode(String branchCode);
    List<Drawdown> findByRiskBand(String riskBand);
    List<Drawdown> findByReference(String reference);
    List<Drawdown> findByApprovedBy(String approvedBy);
    List<Drawdown> findByChannel(String channel);
    List<Drawdown> findByReasonCode(String reasonCode);
    List<Drawdown> findByRegion(String region);
    List<Drawdown> findByExpiryDate(LocalDate expiryDate);
    List<Drawdown> findByExternalId(String externalId);
}
