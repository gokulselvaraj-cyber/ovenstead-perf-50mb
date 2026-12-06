package com.ovenstead.reporting.adapter.repository;

import com.ovenstead.reporting.adapter.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByApprovedBy(String approvedBy);
    List<Subscription> findByChannel(String channel);
    List<Subscription> findByCurrency(String currency);
    List<Subscription> findByReference(String reference);
    List<Subscription> findByEffectiveDate(LocalDate effectiveDate);
    List<Subscription> findByNote(String note);
    List<Subscription> findByExternalId(String externalId);
    List<Subscription> findByBranchCode(String branchCode);
    List<Subscription> findByRiskBand(String riskBand);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByDueDate(LocalDate dueDate);
    List<Subscription> findByStatus(String status);
    List<Subscription> findByAccountId(String accountId);
    List<Subscription> findByProductCode(String productCode);
    List<Subscription> findByRegion(String region);
    List<Subscription> findByExpiryDate(LocalDate expiryDate);
}
