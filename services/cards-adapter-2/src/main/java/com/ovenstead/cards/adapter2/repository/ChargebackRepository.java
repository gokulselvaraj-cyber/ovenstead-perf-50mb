package com.ovenstead.cards.adapter2.repository;

import com.ovenstead.cards.adapter2.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByReasonCode(String reasonCode);
    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByExternalId(String externalId);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByDueDate(LocalDate dueDate);
    List<Chargeback> findByNote(String note);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByStatus(String status);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByCustomerId(String customerId);
    List<Chargeback> findByRegion(String region);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByReference(String reference);
    List<Chargeback> findByCurrency(String currency);
    List<Chargeback> findByRiskBand(String riskBand);
}
