package com.ovenstead.savings.batch.repository;

import com.ovenstead.savings.batch.domain.RateChange;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RateChangeRepository {

    Optional<RateChange> findById(String id);

    RateChange save(RateChange value);

    List<RateChange> findByReasonCode(String reasonCode);
    List<RateChange> findByProductCode(String productCode);
    List<RateChange> findByStatus(String status);
    List<RateChange> findByRiskBand(String riskBand);
    List<RateChange> findByChannel(String channel);
    List<RateChange> findByAccountId(String accountId);
    List<RateChange> findByExpiryDate(LocalDate expiryDate);
    List<RateChange> findByEffectiveDate(LocalDate effectiveDate);
    List<RateChange> findByNote(String note);
    List<RateChange> findByApprovedBy(String approvedBy);
    List<RateChange> findByBranchCode(String branchCode);
    List<RateChange> findByDueDate(LocalDate dueDate);
    List<RateChange> findByCustomerId(String customerId);
    List<RateChange> findByCurrency(String currency);
    List<RateChange> findByExternalId(String externalId);
    List<RateChange> findByReference(String reference);
    List<RateChange> findByRegion(String region);
}
