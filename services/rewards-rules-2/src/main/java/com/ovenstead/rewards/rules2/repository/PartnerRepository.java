package com.ovenstead.rewards.rules2.repository;

import com.ovenstead.rewards.rules2.domain.Partner;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PartnerRepository {

    Optional<Partner> findById(String id);

    Partner save(Partner value);

    List<Partner> findByDueDate(LocalDate dueDate);
    List<Partner> findByRegion(String region);
    List<Partner> findByNote(String note);
    List<Partner> findByExpiryDate(LocalDate expiryDate);
    List<Partner> findByApprovedBy(String approvedBy);
    List<Partner> findByExternalId(String externalId);
    List<Partner> findByProductCode(String productCode);
    List<Partner> findByCustomerId(String customerId);
    List<Partner> findByAccountId(String accountId);
    List<Partner> findByBranchCode(String branchCode);
    List<Partner> findByReasonCode(String reasonCode);
    List<Partner> findByCurrency(String currency);
    List<Partner> findByEffectiveDate(LocalDate effectiveDate);
    List<Partner> findByRiskBand(String riskBand);
    List<Partner> findByChannel(String channel);
    List<Partner> findByStatus(String status);
    List<Partner> findByReference(String reference);
}
