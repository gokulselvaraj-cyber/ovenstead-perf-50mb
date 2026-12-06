package com.ovenstead.insurance.events2.repository;

import com.ovenstead.insurance.events2.domain.Policy;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PolicyRepository {

    Optional<Policy> findById(String id);

    Policy save(Policy value);

    List<Policy> findByRegion(String region);
    List<Policy> findByApprovedBy(String approvedBy);
    List<Policy> findByRiskBand(String riskBand);
    List<Policy> findByExpiryDate(LocalDate expiryDate);
    List<Policy> findByBranchCode(String branchCode);
    List<Policy> findByStatus(String status);
    List<Policy> findByExternalId(String externalId);
    List<Policy> findByAccountId(String accountId);
    List<Policy> findByReasonCode(String reasonCode);
    List<Policy> findByNote(String note);
    List<Policy> findByChannel(String channel);
    List<Policy> findByProductCode(String productCode);
    List<Policy> findByDueDate(LocalDate dueDate);
    List<Policy> findByCustomerId(String customerId);
    List<Policy> findByEffectiveDate(LocalDate effectiveDate);
    List<Policy> findByCurrency(String currency);
    List<Policy> findByReference(String reference);
}
