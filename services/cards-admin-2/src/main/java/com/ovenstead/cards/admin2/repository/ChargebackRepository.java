package com.ovenstead.cards.admin2.repository;

import com.ovenstead.cards.admin2.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByDueDate(LocalDate dueDate);
    List<Chargeback> findByCustomerId(String customerId);
    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByNote(String note);
    List<Chargeback> findByStatus(String status);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByReasonCode(String reasonCode);
    List<Chargeback> findByCurrency(String currency);
    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByReference(String reference);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByExternalId(String externalId);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByRegion(String region);
    List<Chargeback> findByApprovedBy(String approvedBy);
}
