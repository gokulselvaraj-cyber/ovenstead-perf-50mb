package com.ovenstead.mortgages.core.repository;

import com.ovenstead.mortgages.core.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByNote(String note);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByStatus(String status);
}
