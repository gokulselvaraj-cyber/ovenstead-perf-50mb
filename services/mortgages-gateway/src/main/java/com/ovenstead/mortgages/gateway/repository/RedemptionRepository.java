package com.ovenstead.mortgages.gateway.repository;

import com.ovenstead.mortgages.gateway.domain.Redemption;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface RedemptionRepository {

    Optional<Redemption> findById(String id);

    Redemption save(Redemption value);

    List<Redemption> findByCurrency(String currency);
    List<Redemption> findByReasonCode(String reasonCode);
    List<Redemption> findByNote(String note);
    List<Redemption> findByCustomerId(String customerId);
    List<Redemption> findByBranchCode(String branchCode);
    List<Redemption> findByApprovedBy(String approvedBy);
    List<Redemption> findByRiskBand(String riskBand);
    List<Redemption> findByProductCode(String productCode);
    List<Redemption> findByDueDate(LocalDate dueDate);
    List<Redemption> findByReference(String reference);
    List<Redemption> findByExpiryDate(LocalDate expiryDate);
    List<Redemption> findByAccountId(String accountId);
    List<Redemption> findByRegion(String region);
    List<Redemption> findByExternalId(String externalId);
    List<Redemption> findByEffectiveDate(LocalDate effectiveDate);
    List<Redemption> findByChannel(String channel);
    List<Redemption> findByStatus(String status);
}
