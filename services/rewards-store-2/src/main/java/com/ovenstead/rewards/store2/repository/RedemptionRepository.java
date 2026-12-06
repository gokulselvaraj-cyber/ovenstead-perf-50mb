package com.ovenstead.rewards.store2.repository;

import com.ovenstead.rewards.store2.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByChannel(String channel);
    List<Redemption> findByNote(String note);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByStatus(String status);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByReasonCode(String reasonCode);
}
