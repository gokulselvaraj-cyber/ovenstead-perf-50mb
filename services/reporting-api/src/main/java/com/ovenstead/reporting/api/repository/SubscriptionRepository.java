package com.ovenstead.reporting.api.repository;

import com.ovenstead.reporting.api.domain.Subscription;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository {

    Optional<Subscription> findById(String id);

    Subscription save(Subscription value);

    List<Subscription> findByExternalId(String externalId);
    List<Subscription> findByProductCode(String productCode);
    List<Subscription> findByReasonCode(String reasonCode);
    List<Subscription> findByNote(String note);
    List<Subscription> findByReference(String reference);
    List<Subscription> findByDueDate(LocalDate dueDate);
    List<Subscription> findByAccountId(String accountId);
    List<Subscription> findByApprovedBy(String approvedBy);
    List<Subscription> findByExpiryDate(LocalDate expiryDate);
    List<Subscription> findByRiskBand(String riskBand);
    List<Subscription> findByCustomerId(String customerId);
    List<Subscription> findByEffectiveDate(LocalDate effectiveDate);
    List<Subscription> findByRegion(String region);
    List<Subscription> findByChannel(String channel);
    List<Subscription> findByBranchCode(String branchCode);
    List<Subscription> findByStatus(String status);
    List<Subscription> findByCurrency(String currency);
}
