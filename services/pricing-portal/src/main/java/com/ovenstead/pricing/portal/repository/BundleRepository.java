package com.ovenstead.pricing.portal.repository;

import com.ovenstead.pricing.portal.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByStatus(String status);
    List<Bundle> findByChannel(String channel);
    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByCustomerId(String customerId);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByExpiryDate(LocalDate expiryDate);
    List<Bundle> findByRegion(String region);
    List<Bundle> findByDueDate(LocalDate dueDate);
    List<Bundle> findByProductCode(String productCode);
    List<Bundle> findByExternalId(String externalId);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByBranchCode(String branchCode);
    List<Bundle> findByNote(String note);
    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByReference(String reference);
}
