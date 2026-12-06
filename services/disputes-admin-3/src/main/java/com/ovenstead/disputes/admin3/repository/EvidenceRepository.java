package com.ovenstead.disputes.admin3.repository;

import com.ovenstead.disputes.admin3.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByAccountId(String accountId);
    List<Evidence> findByReference(String reference);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByDueDate(LocalDate dueDate);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByExpiryDate(LocalDate expiryDate);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
    List<Evidence> findByStatus(String status);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByNote(String note);
}
