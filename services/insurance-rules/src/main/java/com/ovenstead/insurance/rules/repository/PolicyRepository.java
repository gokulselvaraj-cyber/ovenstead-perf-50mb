package com.ovenstead.insurance.rules.repository;

import com.ovenstead.insurance.rules.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByExternalId(String externalId);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByCurrency(String currency);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByReference(String reference);
    List<Policy> findByChannel(String channel);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByRegion(String region);
    List<Policy> findByBranchCode(String branchCode);
    List<Policy> findByApprovedBy(String approvedBy);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByStatus(String status);
    List<Policy> findByEffectiveDate(LocalDate effectiveDate);
    List<Policy> findByAccountId(String accountId);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByNote(String note);
}
