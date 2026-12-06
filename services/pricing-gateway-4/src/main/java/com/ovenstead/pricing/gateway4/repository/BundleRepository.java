package com.ovenstead.pricing.gateway4.repository;

import com.ovenstead.pricing.gateway4.domain.Bundle;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BundleRepository {

    Optional<Bundle> findById(String id);

    Bundle save(Bundle value);

    List<Bundle> findByReference(String reference);
    List<Bundle> findByRiskBand(String riskBand);
    List<Bundle> findByReasonCode(String reasonCode);
    List<Bundle> findByProductCode(String productCode);
    List<Bundle> findByNote(String note);
    List<Bundle> findByRegion(String region);
    List<Bundle> findByExternalId(String externalId);
    List<Bundle> findByChannel(String channel);
    List<Bundle> findByAccountId(String accountId);
    List<Bundle> findByCurrency(String currency);
    List<Bundle> findByApprovedBy(String approvedBy);
    List<Bundle> findByEffectiveDate(LocalDate effectiveDate);
    List<Bundle> findByStatus(String status);
    List<Bundle> findByDueDate(LocalDate dueDate);
    List<Bundle> findByExpiryDate(LocalDate expiryDate);
    List<Bundle> findByCustomerId(String customerId);
    List<Bundle> findByBranchCode(String branchCode);
}
