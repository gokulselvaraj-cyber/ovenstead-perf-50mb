package com.ovenstead.cards.admin.repository;

import com.ovenstead.cards.admin.domain.Chargeback;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ChargebackRepository {

    Optional<Chargeback> findById(String id);

    Chargeback save(Chargeback value);

    List<Chargeback> findByCustomerId(String customerId);
    List<Chargeback> findByBranchCode(String branchCode);
    List<Chargeback> findByReference(String reference);
    List<Chargeback> findByExpiryDate(LocalDate expiryDate);
    List<Chargeback> findByChannel(String channel);
    List<Chargeback> findByReasonCode(String reasonCode);
    List<Chargeback> findByEffectiveDate(LocalDate effectiveDate);
    List<Chargeback> findByApprovedBy(String approvedBy);
    List<Chargeback> findByRiskBand(String riskBand);
    List<Chargeback> findByAccountId(String accountId);
    List<Chargeback> findByRegion(String region);
    List<Chargeback> findByExternalId(String externalId);
    List<Chargeback> findByStatus(String status);
    List<Chargeback> findByCurrency(String currency);
    List<Chargeback> findByDueDate(LocalDate dueDate);
    List<Chargeback> findByProductCode(String productCode);
    List<Chargeback> findByNote(String note);
}
