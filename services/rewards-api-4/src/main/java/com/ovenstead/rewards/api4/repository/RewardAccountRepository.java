package com.ovenstead.rewards.api4.repository;

import com.ovenstead.rewards.api4.domain.RewardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RewardAccountRepository {

    Optional<RewardAccount> findById(String id);

    RewardAccount save(RewardAccount value);

    List<RewardAccount> findByNote(String note);
    List<RewardAccount> findByExpiryDate(LocalDate expiryDate);
    List<RewardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<RewardAccount> findByCurrency(String currency);
    List<RewardAccount> findByChannel(String channel);
    List<RewardAccount> findByCustomerId(String customerId);
    List<RewardAccount> findByExternalId(String externalId);
    List<RewardAccount> findByStatus(String status);
    List<RewardAccount> findByAccountId(String accountId);
    List<RewardAccount> findByApprovedBy(String approvedBy);
    List<RewardAccount> findByDueDate(LocalDate dueDate);
    List<RewardAccount> findByProductCode(String productCode);
    List<RewardAccount> findByRiskBand(String riskBand);
    List<RewardAccount> findByReference(String reference);
    List<RewardAccount> findByReasonCode(String reasonCode);
    List<RewardAccount> findByBranchCode(String branchCode);
    List<RewardAccount> findByRegion(String region);
}
