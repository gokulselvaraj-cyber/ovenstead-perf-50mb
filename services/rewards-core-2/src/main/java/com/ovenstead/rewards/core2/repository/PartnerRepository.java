package com.ovenstead.rewards.core2.repository;

import com.ovenstead.rewards.core2.domain.Partner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> findById(String id);

    Partner save(Partner value);

    List<Partner> findByExpiryDate(LocalDate expiryDate);
    List<Partner> findByProductCode(String productCode);
    List<Partner> findByReference(String reference);
    List<Partner> findByCurrency(String currency);
    List<Partner> findByNote(String note);
    List<Partner> findByAccountId(String accountId);
    List<Partner> findByEffectiveDate(LocalDate effectiveDate);
    List<Partner> findByReasonCode(String reasonCode);
    List<Partner> findByExternalId(String externalId);
    List<Partner> findByStatus(String status);
    List<Partner> findByRegion(String region);
    List<Partner> findByRiskBand(String riskBand);
    List<Partner> findByBranchCode(String branchCode);
    List<Partner> findByApprovedBy(String approvedBy);
    List<Partner> findByCustomerId(String customerId);
    List<Partner> findByChannel(String channel);
    List<Partner> findByDueDate(LocalDate dueDate);
}
