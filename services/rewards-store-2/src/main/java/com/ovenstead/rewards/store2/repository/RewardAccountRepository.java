package com.ovenstead.rewards.store2.repository;

import com.ovenstead.rewards.store2.domain.RewardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RewardAccountRepository {

    Optional<RewardAccount> findById(String id);

    RewardAccount save(RewardAccount value);

    List<RewardAccount> findByExpiryDate(LocalDate expiryDate);
    List<RewardAccount> findByDueDate(LocalDate dueDate);
    List<RewardAccount> findByExternalId(String externalId);
    List<RewardAccount> findByRiskBand(String riskBand);
    List<RewardAccount> findByChannel(String channel);
    List<RewardAccount> findByBranchCode(String branchCode);
    List<RewardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<RewardAccount> findByNote(String note);
    List<RewardAccount> findByCurrency(String currency);
    List<RewardAccount> findByAccountId(String accountId);
    List<RewardAccount> findByProductCode(String productCode);
    List<RewardAccount> findByReasonCode(String reasonCode);
    List<RewardAccount> findByApprovedBy(String approvedBy);
    List<RewardAccount> findByRegion(String region);
    List<RewardAccount> findByReference(String reference);
    List<RewardAccount> findByStatus(String status);
    List<RewardAccount> findByCustomerId(String customerId);
}
