package com.ovenstead.pricing.gateway2.repository;

import com.ovenstead.pricing.gateway2.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByProductCode(String productCode);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByStatus(String status);
    List<Discount> findByCurrency(String currency);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByChannel(String channel);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByExternalId(String externalId);
    List<Discount> findByNote(String note);
    List<Discount> findByRegion(String region);
    List<Discount> findByReference(String reference);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByDueDate(LocalDate dueDate);
}
