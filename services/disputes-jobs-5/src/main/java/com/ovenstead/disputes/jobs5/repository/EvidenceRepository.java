package com.ovenstead.disputes.jobs5.repository;

import com.ovenstead.disputes.jobs5.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByExpiryDate(LocalDate expiryDate);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
    List<Evidence> findByStatus(String status);
    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByNote(String note);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByDueDate(LocalDate dueDate);
    List<Evidence> findByReference(String reference);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByAccountId(String accountId);
}
