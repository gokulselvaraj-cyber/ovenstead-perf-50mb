package com.ovenstead.disputes.admin3.repository;

import com.ovenstead.disputes.admin3.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByCustomerId(String customerId);
    List<Resolution> findByRiskBand(String riskBand);
    List<Resolution> findByChannel(String channel);
    List<Resolution> findByReference(String reference);
    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByCurrency(String currency);
    List<Resolution> findByExternalId(String externalId);
    List<Resolution> findByRegion(String region);
    List<Resolution> findByApprovedBy(String approvedBy);
    List<Resolution> findByDueDate(LocalDate dueDate);
    List<Resolution> findByProductCode(String productCode);
    List<Resolution> findByEffectiveDate(LocalDate effectiveDate);
    List<Resolution> findByNote(String note);
    List<Resolution> findByBranchCode(String branchCode);
    List<Resolution> findByExpiryDate(LocalDate expiryDate);
    List<Resolution> findByStatus(String status);
    List<Resolution> findByAccountId(String accountId);
}
