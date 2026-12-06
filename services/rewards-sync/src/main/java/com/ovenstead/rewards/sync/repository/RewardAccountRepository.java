package com.ovenstead.rewards.sync.repository;

import com.ovenstead.rewards.sync.domain.RewardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RewardAccountRepository {

    Optional<RewardAccount> findById(String id);

    RewardAccount save(RewardAccount value);

    List<RewardAccount> findByApprovedBy(String approvedBy);
    List<RewardAccount> findByProductCode(String productCode);
    List<RewardAccount> findByChannel(String channel);
    List<RewardAccount> findByExternalId(String externalId);
    List<RewardAccount> findByCustomerId(String customerId);
    List<RewardAccount> findByRiskBand(String riskBand);
    List<RewardAccount> findByDueDate(LocalDate dueDate);
    List<RewardAccount> findByCurrency(String currency);
    List<RewardAccount> findByAccountId(String accountId);
    List<RewardAccount> findByNote(String note);
    List<RewardAccount> findByExpiryDate(LocalDate expiryDate);
    List<RewardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<RewardAccount> findByReference(String reference);
    List<RewardAccount> findByRegion(String region);
    List<RewardAccount> findByBranchCode(String branchCode);
    List<RewardAccount> findByReasonCode(String reasonCode);
    List<RewardAccount> findByStatus(String status);
}
