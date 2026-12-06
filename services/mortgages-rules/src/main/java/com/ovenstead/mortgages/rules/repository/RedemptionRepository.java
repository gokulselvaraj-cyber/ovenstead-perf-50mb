package com.ovenstead.mortgages.rules.repository;

import com.ovenstead.mortgages.rules.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByChannel(String channel);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByNote(String note);
    List<Redemption> findByStatus(String status);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByRiskBand(String riskBand);
}
