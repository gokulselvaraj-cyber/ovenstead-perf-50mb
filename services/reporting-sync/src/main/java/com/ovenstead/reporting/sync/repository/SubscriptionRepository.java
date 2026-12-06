package com.ovenstead.reporting.sync.repository;

import com.ovenstead.reporting.sync.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByExternalId(String externalId);
    List<Subscription> findByCurrency(String currency);
    List<Subscription> findByBranchCode(String branchCode);
    List<Subscription> findByStatus(String status);
    List<Subscription> findByChannel(String channel);
    List<Subscription> findByReference(String reference);
    List<Subscription> findByAccountId(String accountId);
    List<Subscription> findByProductCode(String productCode);
    List<Subscription> findByEffectiveDate(LocalDate effectiveDate);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByNote(String note);
    List<Subscription> findByDueDate(LocalDate dueDate);
    List<Subscription> findByRegion(String region);
    List<Subscription> findByExpiryDate(LocalDate expiryDate);
    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByRiskBand(String riskBand);
    List<Subscription> findByApprovedBy(String approvedBy);
}
