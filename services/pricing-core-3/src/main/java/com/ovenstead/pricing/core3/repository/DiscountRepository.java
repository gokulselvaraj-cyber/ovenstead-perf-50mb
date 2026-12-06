package com.ovenstead.pricing.core3.repository;

import com.ovenstead.pricing.core3.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByExternalId(String externalId);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByCurrency(String currency);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByChannel(String channel);
    List<Discount> findByNote(String note);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByRegion(String region);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByDueDate(LocalDate dueDate);
    List<Discount> findByReference(String reference);
    List<Discount> findByStatus(String status);
}
