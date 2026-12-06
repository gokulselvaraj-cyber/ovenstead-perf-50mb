package com.ovenstead.disputes.rules.repository;

import com.ovenstead.disputes.rules.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByProductCode(String productCode);
    List<Resolution> findByCustomerId(String customerId);
    List<Resolution> findByEffectiveDate(LocalDate effectiveDate);
    List<Resolution> findByReference(String reference);
    List<Resolution> findByAccountId(String accountId);
    List<Resolution> findByExternalId(String externalId);
    List<Resolution> findByApprovedBy(String approvedBy);
    List<Resolution> findByRiskBand(String riskBand);
    List<Resolution> findByCurrency(String currency);
    List<Resolution> findByStatus(String status);
    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByRegion(String region);
    List<Resolution> findByExpiryDate(LocalDate expiryDate);
    List<Resolution> findByBranchCode(String branchCode);
    List<Resolution> findByChannel(String channel);
    List<Resolution> findByDueDate(LocalDate dueDate);
    List<Resolution> findByNote(String note);
}
