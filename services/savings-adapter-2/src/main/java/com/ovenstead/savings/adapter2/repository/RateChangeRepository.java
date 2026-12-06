package com.ovenstead.savings.adapter2.repository;

import com.ovenstead.savings.adapter2.domain.RateChange;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RateChangeRepository {

    Optional<RateChange> findById(String id);

    RateChange save(RateChange value);

    List<RateChange> findByAccountId(String accountId);
    List<RateChange> findByReference(String reference);
    List<RateChange> findByBranchCode(String branchCode);
    List<RateChange> findByRegion(String region);
    List<RateChange> findByExpiryDate(LocalDate expiryDate);
    List<RateChange> findByNote(String note);
    List<RateChange> findByCurrency(String currency);
    List<RateChange> findByRiskBand(String riskBand);
    List<RateChange> findByDueDate(LocalDate dueDate);
    List<RateChange> findByStatus(String status);
    List<RateChange> findByEffectiveDate(LocalDate effectiveDate);
    List<RateChange> findByApprovedBy(String approvedBy);
    List<RateChange> findByExternalId(String externalId);
    List<RateChange> findByCustomerId(String customerId);
    List<RateChange> findByChannel(String channel);
    List<RateChange> findByProductCode(String productCode);
    List<RateChange> findByReasonCode(String reasonCode);
}
