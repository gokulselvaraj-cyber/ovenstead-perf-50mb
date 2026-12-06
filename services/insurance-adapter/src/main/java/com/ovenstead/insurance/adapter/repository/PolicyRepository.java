package com.ovenstead.insurance.adapter.repository;

import com.ovenstead.insurance.adapter.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByExternalId(String externalId);
    List<Policy> findByStatus(String status);
    List<Policy> findByBranchCode(String branchCode);
    List<Policy> findByEffectiveDate(LocalDate effectiveDate);
    List<Policy> findByReference(String reference);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByApprovedBy(String approvedBy);
    List<Policy> findByCurrency(String currency);
    List<Policy> findByChannel(String channel);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByRegion(String region);
    List<Policy> findByAccountId(String accountId);
    List<Policy> findByNote(String note);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByDueDate(LocalDate dueDate);
}
