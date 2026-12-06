package com.ovenstead.insurance.gateway.repository;

import com.ovenstead.insurance.gateway.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByAccountId(String accountId);
    List<Policy> findByExternalId(String externalId);
    List<Policy> findByEffectiveDate(LocalDate effectiveDate);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByCurrency(String currency);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByApprovedBy(String approvedBy);
    List<Policy> findByNote(String note);
    List<Policy> findByChannel(String channel);
    List<Policy> findByStatus(String status);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByRegion(String region);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByReference(String reference);
    List<Policy> findByBranchCode(String branchCode);
}
