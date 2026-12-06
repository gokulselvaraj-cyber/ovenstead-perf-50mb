package com.ovenstead.rewards.admin.repository;

import com.ovenstead.rewards.admin.domain.RewardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RewardAccountRepository {

    Optional<RewardAccount> findById(String id);

    RewardAccount save(RewardAccount value);

    List<RewardAccount> findByAccountId(String accountId);
    List<RewardAccount> findByReasonCode(String reasonCode);
    List<RewardAccount> findByCustomerId(String customerId);
    List<RewardAccount> findByProductCode(String productCode);
    List<RewardAccount> findByBranchCode(String branchCode);
    List<RewardAccount> findByExpiryDate(LocalDate expiryDate);
    List<RewardAccount> findByRegion(String region);
    List<RewardAccount> findByStatus(String status);
    List<RewardAccount> findByNote(String note);
    List<RewardAccount> findByCurrency(String currency);
    List<RewardAccount> findByDueDate(LocalDate dueDate);
    List<RewardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<RewardAccount> findByRiskBand(String riskBand);
    List<RewardAccount> findByExternalId(String externalId);
    List<RewardAccount> findByApprovedBy(String approvedBy);
    List<RewardAccount> findByChannel(String channel);
    List<RewardAccount> findByReference(String reference);
}
