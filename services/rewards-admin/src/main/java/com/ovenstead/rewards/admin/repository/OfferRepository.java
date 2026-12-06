package com.ovenstead.rewards.admin.repository;

import com.ovenstead.rewards.admin.domain.Offer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Optional<Offer> findById(String id);

    Offer save(Offer value);

    List<Offer> findByReference(String reference);
    List<Offer> findByRiskBand(String riskBand);
    List<Offer> findByExternalId(String externalId);
    List<Offer> findByNote(String note);
    List<Offer> findByCurrency(String currency);
    List<Offer> findByReasonCode(String reasonCode);
    List<Offer> findByBranchCode(String branchCode);
    List<Offer> findByProductCode(String productCode);
    List<Offer> findByEffectiveDate(LocalDate effectiveDate);
    List<Offer> findByChannel(String channel);
    List<Offer> findByStatus(String status);
    List<Offer> findByAccountId(String accountId);
    List<Offer> findByApprovedBy(String approvedBy);
    List<Offer> findByExpiryDate(LocalDate expiryDate);
    List<Offer> findByCustomerId(String customerId);
    List<Offer> findByRegion(String region);
    List<Offer> findByDueDate(LocalDate dueDate);
}
