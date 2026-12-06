package com.ovenstead.pricing.jobs.repository;

import com.ovenstead.pricing.jobs.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByReference(String reference);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByProductCode(String productCode);
    List<Bundle> findByStatus(String status);
    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByBranchCode(String branchCode);
    List<Bundle> findByExpiryDate(LocalDate expiryDate);
    List<Bundle> findByExternalId(String externalId);
    List<Bundle> findByDueDate(LocalDate dueDate);
    List<Bundle> findByNote(String note);
    List<Bundle> findByCustomerId(String customerId);
    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByChannel(String channel);
    List<Bundle> findByRegion(String region);
}
