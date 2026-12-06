package com.ovenstead.rewards.api4.repository;

import com.ovenstead.rewards.api4.domain.Partner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> findById(String id);

    Partner save(Partner value);

    List<Partner> findByDueDate(LocalDate dueDate);
    List<Partner> findByNote(String note);
    List<Partner> findByExpiryDate(LocalDate expiryDate);
    List<Partner> findByExternalId(String externalId);
    List<Partner> findByApprovedBy(String approvedBy);
    List<Partner> findByChannel(String channel);
    List<Partner> findByReference(String reference);
    List<Partner> findByEffectiveDate(LocalDate effectiveDate);
    List<Partner> findByAccountId(String accountId);
    List<Partner> findByStatus(String status);
    List<Partner> findByRegion(String region);
    List<Partner> findByCustomerId(String customerId);
    List<Partner> findByCurrency(String currency);
    List<Partner> findByBranchCode(String branchCode);
    List<Partner> findByProductCode(String productCode);
    List<Partner> findByRiskBand(String riskBand);
    List<Partner> findByReasonCode(String reasonCode);
}
