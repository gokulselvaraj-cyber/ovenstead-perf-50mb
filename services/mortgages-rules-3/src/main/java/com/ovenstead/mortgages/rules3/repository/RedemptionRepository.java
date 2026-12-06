package com.ovenstead.mortgages.rules3.repository;

import com.ovenstead.mortgages.rules3.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByNote(String note);
    List<Redemption> findByStatus(String status);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByRegion(String region);
}
