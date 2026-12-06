package com.ovenstead.insurance.batch.repository;

import com.ovenstead.insurance.batch.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByReference(String reference);
    List<Policy> findByExternalId(String externalId);
    List<Policy> findByNote(String note);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByEffectiveDate(LocalDate effectiveDate);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByStatus(String status);
    List<Policy> findByCurrency(String currency);
    List<Policy> findByChannel(String channel);
    List<Policy> findByAccountId(String accountId);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByRegion(String region);
    List<Policy> findByApprovedBy(String approvedBy);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByBranchCode(String branchCode);
}
