package com.ovenstead.reporting.adapter2.repository;

import com.ovenstead.reporting.adapter2.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByProductCode(String productCode);
    List<Subscription> findByCurrency(String currency);
    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByDueDate(LocalDate dueDate);
    List<Subscription> findByApprovedBy(String approvedBy);
    List<Subscription> findByRiskBand(String riskBand);
    List<Subscription> findByExpiryDate(LocalDate expiryDate);
    List<Subscription> findByStatus(String status);
    List<Subscription> findByRegion(String region);
    List<Subscription> findByEffectiveDate(LocalDate effectiveDate);
    List<Subscription> findByChannel(String channel);
    List<Subscription> findByReference(String reference);
    List<Subscription> findByAccountId(String accountId);
    List<Subscription> findByBranchCode(String branchCode);
    List<Subscription> findByNote(String note);
    List<Subscription> findByExternalId(String externalId);
}
