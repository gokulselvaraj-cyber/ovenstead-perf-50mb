package com.ovenstead.disputes.store.repository;

import com.ovenstead.disputes.store.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByExpiryDate(LocalDate expiryDate);
    List<Evidence> findByAccountId(String accountId);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByStatus(String status);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
    List<Evidence> findByNote(String note);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByDueDate(LocalDate dueDate);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByReference(String reference);
}
