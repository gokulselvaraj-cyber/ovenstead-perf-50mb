package com.ovenstead.disputes.sync2.repository;

import com.ovenstead.disputes.sync2.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByNote(String note);
    List<Resolution> findByProductCode(String productCode);
    List<Resolution> findByExpiryDate(LocalDate expiryDate);
    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByCurrency(String currency);
    List<Resolution> findByDueDate(LocalDate dueDate);
    List<Resolution> findByRiskBand(String riskBand);
    List<Resolution> findByChannel(String channel);
    List<Resolution> findByRegion(String region);
    List<Resolution> findByExternalId(String externalId);
    List<Resolution> findByCustomerId(String customerId);
    List<Resolution> findByBranchCode(String branchCode);
    List<Resolution> findByReference(String reference);
    List<Resolution> findByAccountId(String accountId);
    List<Resolution> findByEffectiveDate(LocalDate effectiveDate);
    List<Resolution> findByApprovedBy(String approvedBy);
    List<Resolution> findByStatus(String status);
}
