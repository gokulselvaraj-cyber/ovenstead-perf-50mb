package com.ovenstead.pricing.api3.repository;

import com.ovenstead.pricing.api3.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByRegion(String region);
    List<Bundle> findByCustomerId(String customerId);
    List<Bundle> findByProductCode(String productCode);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByDueDate(LocalDate dueDate);
    List<Bundle> findByStatus(String status);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByExternalId(String externalId);
    List<Bundle> findByChannel(String channel);
    List<Bundle> findByBranchCode(String branchCode);
    List<Bundle> findByReference(String reference);
    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByExpiryDate(LocalDate expiryDate);
    List<Bundle> findByNote(String note);
}
