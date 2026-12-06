package com.ovenstead.rewards.store2.repository;

import com.ovenstead.rewards.store2.domain.Partner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> findById(String id);

    Partner save(Partner value);

    List<Partner> findByChannel(String channel);
    List<Partner> findByNote(String note);
    List<Partner> findByCustomerId(String customerId);
    List<Partner> findByStatus(String status);
    List<Partner> findByRiskBand(String riskBand);
    List<Partner> findByEffectiveDate(LocalDate effectiveDate);
    List<Partner> findByAccountId(String accountId);
    List<Partner> findByReasonCode(String reasonCode);
    List<Partner> findByBranchCode(String branchCode);
    List<Partner> findByCurrency(String currency);
    List<Partner> findByRegion(String region);
    List<Partner> findByProductCode(String productCode);
    List<Partner> findByDueDate(LocalDate dueDate);
    List<Partner> findByExternalId(String externalId);
    List<Partner> findByApprovedBy(String approvedBy);
    List<Partner> findByExpiryDate(LocalDate expiryDate);
    List<Partner> findByReference(String reference);
}
