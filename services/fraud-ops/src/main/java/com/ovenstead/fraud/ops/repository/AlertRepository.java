package com.ovenstead.fraud.ops.repository;

import com.ovenstead.fraud.ops.domain.Alert;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AlertRepository {

    Optional<Alert> findById(String id);

    Alert save(Alert value);

    List<Alert> findByAccountId(String accountId);
    List<Alert> findByCurrency(String currency);
    List<Alert> findByEffectiveDate(LocalDate effectiveDate);
    List<Alert> findByBranchCode(String branchCode);
    List<Alert> findByDueDate(LocalDate dueDate);
    List<Alert> findByExternalId(String externalId);
    List<Alert> findByRiskBand(String riskBand);
    List<Alert> findByCustomerId(String customerId);
    List<Alert> findByRegion(String region);
    List<Alert> findByExpiryDate(LocalDate expiryDate);
    List<Alert> findByApprovedBy(String approvedBy);
    List<Alert> findByProductCode(String productCode);
    List<Alert> findByStatus(String status);
    List<Alert> findByNote(String note);
    List<Alert> findByReasonCode(String reasonCode);
    List<Alert> findByChannel(String channel);
    List<Alert> findByReference(String reference);
}
