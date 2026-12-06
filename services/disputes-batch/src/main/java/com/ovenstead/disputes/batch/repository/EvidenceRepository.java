package com.ovenstead.disputes.batch.repository;

import com.ovenstead.disputes.batch.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByNote(String note);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByExpiryDate(LocalDate expiryDate);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByAccountId(String accountId);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByReference(String reference);
    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByDueDate(LocalDate dueDate);
    List<Evidence> findByStatus(String status);
}
