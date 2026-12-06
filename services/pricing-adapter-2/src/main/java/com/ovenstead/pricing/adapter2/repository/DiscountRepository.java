package com.ovenstead.pricing.adapter2.repository;

import com.ovenstead.pricing.adapter2.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByExternalId(String externalId);
    List<Discount> findByStatus(String status);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByChannel(String channel);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByNote(String note);
    List<Discount> findByDueDate(LocalDate dueDate);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByRegion(String region);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByReference(String reference);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByCurrency(String currency);
}
