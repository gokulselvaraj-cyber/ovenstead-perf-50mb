package com.ovenstead.pricing.portal.repository;

import com.ovenstead.pricing.portal.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByStatus(String status);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByNote(String note);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByChannel(String channel);
    List<Discount> findByReference(String reference);
    List<Discount> findByDueDate(LocalDate dueDate);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByRegion(String region);
    List<Discount> findByExternalId(String externalId);
    List<Discount> findByCurrency(String currency);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByRiskBand(String riskBand);
}
