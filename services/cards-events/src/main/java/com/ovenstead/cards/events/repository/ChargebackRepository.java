package com.ovenstead.cards.events.repository;

import com.ovenstead.cards.events.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByNote(String note);
    List<Chargeback> findByCustomerId(String customerId);
    List<Chargeback> findByReasonCode(String reasonCode);
    List<Chargeback> findByRegion(String region);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByStatus(String status);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByDueDate(LocalDate dueDate);
    List<Chargeback> findByCurrency(String currency);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByExternalId(String externalId);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByReference(String reference);
}
