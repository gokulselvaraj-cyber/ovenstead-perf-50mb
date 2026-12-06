package com.ovenstead.pricing.store2.repository;

import com.ovenstead.pricing.store2.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByChannel(String channel);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByDueDate(LocalDate dueDate);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByStatus(String status);
    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByReference(String reference);
    List<Discount> findByRegion(String region);
    List<Discount> findByExternalId(String externalId);
    List<Discount> findByNote(String note);
    List<Discount> findByCurrency(String currency);
}
