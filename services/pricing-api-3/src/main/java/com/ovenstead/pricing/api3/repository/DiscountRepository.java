package com.ovenstead.pricing.api3.repository;

import com.ovenstead.pricing.api3.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByExternalId(String externalId);
    List<Discount> findByCurrency(String currency);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByReference(String reference);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByNote(String note);
    List<Discount> findByChannel(String channel);
    List<Discount> findByRegion(String region);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByStatus(String status);
    List<Discount> findByDueDate(LocalDate dueDate);
    List<Discount> findByApprovedBy(String approvedBy);
}
