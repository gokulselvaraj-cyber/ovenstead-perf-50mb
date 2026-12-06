package com.ovenstead.disputes.rules.repository;

import com.ovenstead.disputes.rules.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByReference(String reference);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByNote(String note);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByAccountId(String accountId);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByDueDate(LocalDate dueDate);
    List<Evidence> findByStatus(String status);
    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByExpiryDate(LocalDate expiryDate);
}
