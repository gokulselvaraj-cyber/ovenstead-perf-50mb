package com.ovenstead.disputes.portal2.repository;

import com.ovenstead.disputes.portal2.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByReference(String reference);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByStatus(String status);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByAccountId(String accountId);
    List<Evidence> findByExpiryDate(LocalDate expiryDate);
    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByNote(String note);
    List<Evidence> findByDueDate(LocalDate dueDate);
}
