package com.ovenstead.cards.ops2.repository;

import com.ovenstead.cards.ops2.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByExternalId(String externalId);
    List<Chargeback> findByCurrency(String currency);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByStatus(String status);
    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByReasonCode(String reasonCode);
    List<Chargeback> findByCustomerId(String customerId);
    List<Chargeback> findByNote(String note);
    List<Chargeback> findByDueDate(LocalDate dueDate);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByRegion(String region);
    List<Chargeback> findByReference(String reference);
}
