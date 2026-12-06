package com.ovenstead.pricing.portal3.repository;

import com.ovenstead.pricing.portal3.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByExpiryDate(LocalDate expiryDate);
    List<Bundle> findByChannel(String channel);
    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByRegion(String region);
    List<Bundle> findByBranchCode(String branchCode);
    List<Bundle> findByProductCode(String productCode);
    List<Bundle> findByReference(String reference);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByNote(String note);
    List<Bundle> findByStatus(String status);
    List<Bundle> findByDueDate(LocalDate dueDate);
    List<Bundle> findByCustomerId(String customerId);
    List<Bundle> findByExternalId(String externalId);
}
