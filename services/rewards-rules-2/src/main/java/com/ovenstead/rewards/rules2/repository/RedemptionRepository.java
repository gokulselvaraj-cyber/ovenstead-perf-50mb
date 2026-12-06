package com.ovenstead.rewards.rules2.repository;

import com.ovenstead.rewards.rules2.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByStatus(String status);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByNote(String note);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByApprovedBy(String approvedBy);
}
