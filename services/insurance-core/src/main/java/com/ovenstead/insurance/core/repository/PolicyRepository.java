package com.ovenstead.insurance.core.repository;

import com.ovenstead.insurance.core.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByCurrency(String currency);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByReference(String reference);
    List<Policy> findByBranchCode(String branchCode);
    List<Policy> findByNote(String note);
    List<Policy> findByRegion(String region);
    List<Policy> findByChannel(String channel);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByStatus(String status);
    List<Policy> findByAccountId(String accountId);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByEffectiveDate(LocalDate effectiveDate);
    List<Policy> findByExternalId(String externalId);
    List<Policy> findByApprovedBy(String approvedBy);
}
