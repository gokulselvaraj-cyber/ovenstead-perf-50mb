package com.ovenstead.pricing.store.repository;

import com.ovenstead.pricing.store.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByExternalId(String externalId);
    List<Bundle> findByExpiryDate(LocalDate expiryDate);
    List<Bundle> findByReference(String reference);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByCustomerId(String customerId);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByChannel(String channel);
    List<Bundle> findByRegion(String region);
    List<Bundle> findByBranchCode(String branchCode);
    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByProductCode(String productCode);
    List<Bundle> findByDueDate(LocalDate dueDate);
    List<Bundle> findByNote(String note);
    List<Bundle> findByStatus(String status);
}
