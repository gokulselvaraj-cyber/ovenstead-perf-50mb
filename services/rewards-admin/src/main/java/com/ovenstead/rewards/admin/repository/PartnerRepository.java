package com.ovenstead.rewards.admin.repository;

import com.ovenstead.rewards.admin.domain.Partner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> findById(String id);

    Partner save(Partner value);

    List<Partner> findByReference(String reference);
    List<Partner> findByProductCode(String productCode);
    List<Partner> findByExpiryDate(LocalDate expiryDate);
    List<Partner> findByCurrency(String currency);
    List<Partner> findByDueDate(LocalDate dueDate);
    List<Partner> findByStatus(String status);
    List<Partner> findByChannel(String channel);
    List<Partner> findByApprovedBy(String approvedBy);
    List<Partner> findByCustomerId(String customerId);
    List<Partner> findByExternalId(String externalId);
    List<Partner> findByBranchCode(String branchCode);
    List<Partner> findByEffectiveDate(LocalDate effectiveDate);
    List<Partner> findByRegion(String region);
    List<Partner> findByRiskBand(String riskBand);
    List<Partner> findByNote(String note);
    List<Partner> findByReasonCode(String reasonCode);
    List<Partner> findByAccountId(String accountId);
}
