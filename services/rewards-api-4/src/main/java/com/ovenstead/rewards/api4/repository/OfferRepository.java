package com.ovenstead.rewards.api4.repository;

import com.ovenstead.rewards.api4.domain.Offer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Optional<Offer> findById(String id);

    Offer save(Offer value);

    List<Offer> findByNote(String note);
    List<Offer> findByCurrency(String currency);
    List<Offer> findByStatus(String status);
    List<Offer> findByDueDate(LocalDate dueDate);
    List<Offer> findByReference(String reference);
    List<Offer> findByRiskBand(String riskBand);
    List<Offer> findByApprovedBy(String approvedBy);
    List<Offer> findByEffectiveDate(LocalDate effectiveDate);
    List<Offer> findByAccountId(String accountId);
    List<Offer> findByChannel(String channel);
    List<Offer> findByProductCode(String productCode);
    List<Offer> findByRegion(String region);
    List<Offer> findByExternalId(String externalId);
    List<Offer> findByExpiryDate(LocalDate expiryDate);
    List<Offer> findByReasonCode(String reasonCode);
    List<Offer> findByBranchCode(String branchCode);
    List<Offer> findByCustomerId(String customerId);
}
