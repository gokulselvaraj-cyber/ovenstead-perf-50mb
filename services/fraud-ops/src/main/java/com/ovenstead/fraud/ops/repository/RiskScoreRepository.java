package com.ovenstead.fraud.ops.repository;

import com.ovenstead.fraud.ops.domain.RiskScore;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RiskScoreRepository {

    Optional<RiskScore> findById(String id);

    RiskScore save(RiskScore value);

    List<RiskScore> findByCurrency(String currency);
    List<RiskScore> findByNote(String note);
    List<RiskScore> findByStatus(String status);
    List<RiskScore> findByProductCode(String productCode);
    List<RiskScore> findByRegion(String region);
    List<RiskScore> findByReference(String reference);
    List<RiskScore> findByCustomerId(String customerId);
    List<RiskScore> findByReasonCode(String reasonCode);
    List<RiskScore> findByApprovedBy(String approvedBy);
    List<RiskScore> findByBranchCode(String branchCode);
    List<RiskScore> findByAccountId(String accountId);
    List<RiskScore> findByExternalId(String externalId);
    List<RiskScore> findByChannel(String channel);
    List<RiskScore> findByRiskBand(String riskBand);
    List<RiskScore> findByExpiryDate(LocalDate expiryDate);
    List<RiskScore> findByEffectiveDate(LocalDate effectiveDate);
    List<RiskScore> findByDueDate(LocalDate dueDate);
}
