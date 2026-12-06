package com.ovenstead.fraud.core.repository;

import com.ovenstead.fraud.core.domain.Alert;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AlertRepository {

    Optional<Alert> findById(String id);

    Alert save(Alert value);

    List<Alert> findByApprovedBy(String approvedBy);
    List<Alert> findByCustomerId(String customerId);
    List<Alert> findByCurrency(String currency);
    List<Alert> findByRiskBand(String riskBand);
    List<Alert> findByRegion(String region);
    List<Alert> findByReference(String reference);
    List<Alert> findByChannel(String channel);
    List<Alert> findByAccountId(String accountId);
    List<Alert> findByExpiryDate(LocalDate expiryDate);
    List<Alert> findByReasonCode(String reasonCode);
    List<Alert> findByStatus(String status);
    List<Alert> findByProductCode(String productCode);
    List<Alert> findByExternalId(String externalId);
    List<Alert> findByEffectiveDate(LocalDate effectiveDate);
    List<Alert> findByDueDate(LocalDate dueDate);
    List<Alert> findByBranchCode(String branchCode);
    List<Alert> findByNote(String note);
}
