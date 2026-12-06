package com.ovenstead.cards.ops.repository;

import com.ovenstead.cards.ops.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByRegion(String region);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByReasonCode(String reasonCode);
    List<Chargeback> findByDueDate(LocalDate dueDate);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByCustomerId(String customerId);
    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByExternalId(String externalId);
    List<Chargeback> findByNote(String note);
    List<Chargeback> findByCurrency(String currency);
    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByStatus(String status);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByReference(String reference);
}
