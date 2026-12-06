package com.ovenstead.disputes.jobs5.repository;

import com.ovenstead.disputes.jobs5.domain.Resolution;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ResolutionRepository {

    Optional<Resolution> findById(String id);

    Resolution save(Resolution value);

    List<Resolution> findByCurrency(String currency);
    List<Resolution> findByNote(String note);
    List<Resolution> findByReference(String reference);
    List<Resolution> findByExternalId(String externalId);
    List<Resolution> findByStatus(String status);
    List<Resolution> findByApprovedBy(String approvedBy);
    List<Resolution> findByBranchCode(String branchCode);
    List<Resolution> findByExpiryDate(LocalDate expiryDate);
    List<Resolution> findByRegion(String region);
    List<Resolution> findByReasonCode(String reasonCode);
    List<Resolution> findByAccountId(String accountId);
    List<Resolution> findByRiskBand(String riskBand);
    List<Resolution> findByCustomerId(String customerId);
    List<Resolution> findByDueDate(LocalDate dueDate);
    List<Resolution> findByEffectiveDate(LocalDate effectiveDate);
    List<Resolution> findByChannel(String channel);
    List<Resolution> findByProductCode(String productCode);
}
