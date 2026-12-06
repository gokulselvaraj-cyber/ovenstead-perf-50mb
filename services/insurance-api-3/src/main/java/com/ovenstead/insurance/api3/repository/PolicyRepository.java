package com.ovenstead.insurance.api3.repository;

import com.ovenstead.insurance.api3.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByApprovedBy(String approvedBy);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByBranchCode(String branchCode);
    List<Policy> findByStatus(String status);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByNote(String note);
    List<Policy> findByEffectiveDate(LocalDate effectiveDate);
    List<Policy> findByChannel(String channel);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByReference(String reference);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByRegion(String region);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByCurrency(String currency);
    List<Policy> findByAccountId(String accountId);
    List<Policy> findByExternalId(String externalId);
}
