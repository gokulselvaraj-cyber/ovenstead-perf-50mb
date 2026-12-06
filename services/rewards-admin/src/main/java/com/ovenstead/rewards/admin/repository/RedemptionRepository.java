package com.ovenstead.rewards.admin.repository;

import com.ovenstead.rewards.admin.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByStatus(String status);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByNote(String note);
}
