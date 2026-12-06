package com.ovenstead.rewards.rules2.repository;

import com.ovenstead.rewards.rules2.domain.Offer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface OfferRepository {

    Optional<Offer> findById(String id);

    Offer save(Offer value);

    List<Offer> findByExternalId(String externalId);
    List<Offer> findByProductCode(String productCode);
    List<Offer> findByAccountId(String accountId);
    List<Offer> findByEffectiveDate(LocalDate effectiveDate);
    List<Offer> findByRiskBand(String riskBand);
    List<Offer> findByStatus(String status);
    List<Offer> findByChannel(String channel);
    List<Offer> findByCurrency(String currency);
    List<Offer> findByBranchCode(String branchCode);
    List<Offer> findByRegion(String region);
    List<Offer> findByApprovedBy(String approvedBy);
    List<Offer> findByExpiryDate(LocalDate expiryDate);
    List<Offer> findByReasonCode(String reasonCode);
    List<Offer> findByCustomerId(String customerId);
    List<Offer> findByNote(String note);
    List<Offer> findByReference(String reference);
    List<Offer> findByDueDate(LocalDate dueDate);
}
