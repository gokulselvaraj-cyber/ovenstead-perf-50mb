package com.ovenstead.disputes.portal2.repository;

import com.ovenstead.disputes.portal2.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByAccountId(String accountId);
    List<Resolution> findByBranchCode(String branchCode);
    List<Resolution> findByExpiryDate(LocalDate expiryDate);
    List<Resolution> findByReference(String reference);
    List<Resolution> findByDueDate(LocalDate dueDate);
    List<Resolution> findByCurrency(String currency);
    List<Resolution> findByEffectiveDate(LocalDate effectiveDate);
    List<Resolution> findByNote(String note);
    List<Resolution> findByStatus(String status);
    List<Resolution> findByChannel(String channel);
    List<Resolution> findByCustomerId(String customerId);
    List<Resolution> findByRegion(String region);
    List<Resolution> findByApprovedBy(String approvedBy);
    List<Resolution> findByProductCode(String productCode);
    List<Resolution> findByExternalId(String externalId);
    List<Resolution> findByRiskBand(String riskBand);
}
