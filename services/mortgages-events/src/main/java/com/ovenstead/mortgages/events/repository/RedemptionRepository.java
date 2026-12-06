package com.ovenstead.mortgages.events.repository;

import com.ovenstead.mortgages.events.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByStatus(String status);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByNote(String note);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByRegion(String region);
}
