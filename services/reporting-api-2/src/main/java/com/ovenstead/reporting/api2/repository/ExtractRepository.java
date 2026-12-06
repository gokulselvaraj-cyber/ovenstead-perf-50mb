package com.ovenstead.reporting.api2.repository;

import com.ovenstead.reporting.api2.domain.Extract;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ExtractRepository {

    Optional<Extract> findById(String id);

    Extract save(Extract value);

    List<Extract> findByReasonCode(String reasonCode);
    List<Extract> findByAccountId(String accountId);
    List<Extract> findByCustomerId(String customerId);
    List<Extract> findByRegion(String region);
    List<Extract> findByNote(String note);
    List<Extract> findByRiskBand(String riskBand);
    List<Extract> findByDueDate(LocalDate dueDate);
    List<Extract> findByExternalId(String externalId);
    List<Extract> findByProductCode(String productCode);
    List<Extract> findByExpiryDate(LocalDate expiryDate);
    List<Extract> findByChannel(String channel);
    List<Extract> findByApprovedBy(String approvedBy);
    List<Extract> findByBranchCode(String branchCode);
    List<Extract> findByReference(String reference);
    List<Extract> findByCurrency(String currency);
    List<Extract> findByEffectiveDate(LocalDate effectiveDate);
    List<Extract> findByStatus(String status);
}
