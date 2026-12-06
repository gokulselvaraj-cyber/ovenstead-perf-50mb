package com.ovenstead.pricing.portal3.repository;

import com.ovenstead.pricing.portal3.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByCurrency(String currency);
    List<Discount> findByExternalId(String externalId);
    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByDueDate(LocalDate dueDate);
    List<Discount> findByNote(String note);
    List<Discount> findByReference(String reference);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByRegion(String region);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByStatus(String status);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByChannel(String channel);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByApprovedBy(String approvedBy);
}
