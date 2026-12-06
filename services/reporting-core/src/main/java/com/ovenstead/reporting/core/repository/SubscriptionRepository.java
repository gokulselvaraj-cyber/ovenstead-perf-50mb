package com.ovenstead.reporting.core.repository;

import com.ovenstead.reporting.core.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByAccountId(String accountId);
    List<Subscription> findByNote(String note);
    List<Subscription> findByExpiryDate(LocalDate expiryDate);
    List<Subscription> findByReference(String reference);
    List<Subscription> findByDueDate(LocalDate dueDate);
    List<Subscription> findByChannel(String channel);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByRiskBand(String riskBand);
    List<Subscription> findByApprovedBy(String approvedBy);
    List<Subscription> findByRegion(String region);
    List<Subscription> findByEffectiveDate(LocalDate effectiveDate);
    List<Subscription> findByBranchCode(String branchCode);
    List<Subscription> findByCurrency(String currency);
    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByExternalId(String externalId);
    List<Subscription> findByStatus(String status);
    List<Subscription> findByProductCode(String productCode);
}
