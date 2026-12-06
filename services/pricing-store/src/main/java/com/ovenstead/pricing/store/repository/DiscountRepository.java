package com.ovenstead.pricing.store.repository;

import com.ovenstead.pricing.store.domain.Discount;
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
    List<Discount> findByRegion(String region);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
    List<Discount> findByReference(String reference);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByStatus(String status);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByChannel(String channel);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByNote(String note);
}
