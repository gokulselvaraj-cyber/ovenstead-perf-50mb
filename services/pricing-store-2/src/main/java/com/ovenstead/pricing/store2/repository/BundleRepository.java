package com.ovenstead.pricing.store2.repository;

import com.ovenstead.pricing.store2.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByCustomerId(String customerId);
    List<Bundle> findByRegion(String region);
    List<Bundle> findByDueDate(LocalDate dueDate);
    List<Bundle> findByExternalId(String externalId);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByNote(String note);
    List<Bundle> findByExpiryDate(LocalDate expiryDate);
    List<Bundle> findByReference(String reference);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByStatus(String status);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByBranchCode(String branchCode);
    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByProductCode(String productCode);
    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByChannel(String channel);
}
