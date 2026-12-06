package com.ovenstead.fraud.core2.repository;

import com.ovenstead.fraud.core2.domain.Alert;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AlertRepository {

    Optional<Alert> findById(String id);

    Alert save(Alert value);

    List<Alert> findByExternalId(String externalId);
    List<Alert> findByRiskBand(String riskBand);
    List<Alert> findByRegion(String region);
    List<Alert> findByStatus(String status);
    List<Alert> findByProductCode(String productCode);
    List<Alert> findByReasonCode(String reasonCode);
    List<Alert> findByChannel(String channel);
    List<Alert> findByCustomerId(String customerId);
    List<Alert> findByExpiryDate(LocalDate expiryDate);
    List<Alert> findByDueDate(LocalDate dueDate);
    List<Alert> findByEffectiveDate(LocalDate effectiveDate);
    List<Alert> findByAccountId(String accountId);
    List<Alert> findByApprovedBy(String approvedBy);
    List<Alert> findByNote(String note);
    List<Alert> findByCurrency(String currency);
    List<Alert> findByReference(String reference);
    List<Alert> findByBranchCode(String branchCode);
}
