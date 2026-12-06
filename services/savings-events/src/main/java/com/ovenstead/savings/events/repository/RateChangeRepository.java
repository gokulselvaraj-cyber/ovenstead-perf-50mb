package com.ovenstead.savings.events.repository;

import com.ovenstead.savings.events.domain.RateChange;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RateChangeRepository {

    Optional<RateChange> findById(String id);

    RateChange save(RateChange value);

    List<RateChange> findByStatus(String status);
    List<RateChange> findByDueDate(LocalDate dueDate);
    List<RateChange> findByChannel(String channel);
    List<RateChange> findByReference(String reference);
    List<RateChange> findByAccountId(String accountId);
    List<RateChange> findByRegion(String region);
    List<RateChange> findByRiskBand(String riskBand);
    List<RateChange> findByCustomerId(String customerId);
    List<RateChange> findByReasonCode(String reasonCode);
    List<RateChange> findByCurrency(String currency);
    List<RateChange> findByApprovedBy(String approvedBy);
    List<RateChange> findByNote(String note);
    List<RateChange> findByEffectiveDate(LocalDate effectiveDate);
    List<RateChange> findByExternalId(String externalId);
    List<RateChange> findByExpiryDate(LocalDate expiryDate);
    List<RateChange> findByProductCode(String productCode);
    List<RateChange> findByBranchCode(String branchCode);
}
