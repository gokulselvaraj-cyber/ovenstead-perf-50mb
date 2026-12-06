package com.ovenstead.disputes.ops2.repository;

import com.ovenstead.disputes.ops2.domain.Evidence;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EvidenceRepository {

    Optional<Evidence> findById(String id);

    Evidence save(Evidence value);

    List<Evidence> findByCurrency(String currency);
    List<Evidence> findByReasonCode(String reasonCode);
    List<Evidence> findByRiskBand(String riskBand);
    List<Evidence> findByApprovedBy(String approvedBy);
    List<Evidence> findByNote(String note);
    List<Evidence> findByDueDate(LocalDate dueDate);
    List<Evidence> findByProductCode(String productCode);
    List<Evidence> findByChannel(String channel);
    List<Evidence> findByReference(String reference);
    List<Evidence> findByExternalId(String externalId);
    List<Evidence> findByExpiryDate(LocalDate expiryDate);
    List<Evidence> findByCustomerId(String customerId);
    List<Evidence> findByAccountId(String accountId);
    List<Evidence> findByRegion(String region);
    List<Evidence> findByStatus(String status);
    List<Evidence> findByBranchCode(String branchCode);
    List<Evidence> findByEffectiveDate(LocalDate effectiveDate);
}
