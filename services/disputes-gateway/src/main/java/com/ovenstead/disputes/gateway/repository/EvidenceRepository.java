package com.ovenstead.disputes.gateway.repository;

import com.ovenstead.disputes.gateway.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
    List<Evidence> findByAccountId(String accountId);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByStatus(String status);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByReference(String reference);
    List<Evidence> findByDueDate(LocalDate dueDate);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByNote(String note);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByExpiryDate(LocalDate expiryDate);
}
