package com.ovenstead.rewards.sync.repository;

import com.ovenstead.rewards.sync.domain.Offer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Optional<Offer> findById(String id);

    Offer save(Offer value);

    List<Offer> findByExpiryDate(LocalDate expiryDate);
    List<Offer> findByExternalId(String externalId);
    List<Offer> findByReasonCode(String reasonCode);
    List<Offer> findByBranchCode(String branchCode);
    List<Offer> findByRiskBand(String riskBand);
    List<Offer> findByCurrency(String currency);
    List<Offer> findByProductCode(String productCode);
    List<Offer> findByRegion(String region);
    List<Offer> findByEffectiveDate(LocalDate effectiveDate);
    List<Offer> findByStatus(String status);
    List<Offer> findByDueDate(LocalDate dueDate);
    List<Offer> findByApprovedBy(String approvedBy);
    List<Offer> findByNote(String note);
    List<Offer> findByAccountId(String accountId);
    List<Offer> findByChannel(String channel);
    List<Offer> findByCustomerId(String customerId);
    List<Offer> findByReference(String reference);
}
