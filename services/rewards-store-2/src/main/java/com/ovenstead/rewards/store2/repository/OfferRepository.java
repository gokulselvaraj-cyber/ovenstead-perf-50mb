package com.ovenstead.rewards.store2.repository;

import com.ovenstead.rewards.store2.domain.Offer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Optional<Offer> findById(String id);

    Offer save(Offer value);

    List<Offer> findByExternalId(String externalId);
    List<Offer> findByChannel(String channel);
    List<Offer> findByApprovedBy(String approvedBy);
    List<Offer> findByReasonCode(String reasonCode);
    List<Offer> findByProductCode(String productCode);
    List<Offer> findByReference(String reference);
    List<Offer> findByCurrency(String currency);
    List<Offer> findByEffectiveDate(LocalDate effectiveDate);
    List<Offer> findByExpiryDate(LocalDate expiryDate);
    List<Offer> findByCustomerId(String customerId);
    List<Offer> findByDueDate(LocalDate dueDate);
    List<Offer> findByRegion(String region);
    List<Offer> findByAccountId(String accountId);
    List<Offer> findByBranchCode(String branchCode);
    List<Offer> findByStatus(String status);
    List<Offer> findByRiskBand(String riskBand);
    List<Offer> findByNote(String note);
}
