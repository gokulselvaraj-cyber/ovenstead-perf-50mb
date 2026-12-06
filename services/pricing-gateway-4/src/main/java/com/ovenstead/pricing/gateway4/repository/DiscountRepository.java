package com.ovenstead.pricing.gateway4.repository;

import com.ovenstead.pricing.gateway4.domain.Discount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DiscountRepository {

    Optional<Discount> findById(String id);

    Discount save(Discount value);

    List<Discount> findByReference(String reference);
    List<Discount> findByNote(String note);
    List<Discount> findByApprovedBy(String approvedBy);
    List<Discount> findByExpiryDate(LocalDate expiryDate);
    List<Discount> findByBranchCode(String branchCode);
    List<Discount> findByReasonCode(String reasonCode);
    List<Discount> findByProductCode(String productCode);
    List<Discount> findByAccountId(String accountId);
    List<Discount> findByRiskBand(String riskBand);
    List<Discount> findByCustomerId(String customerId);
    List<Discount> findByStatus(String status);
    List<Discount> findByCurrency(String currency);
    List<Discount> findByRegion(String region);
    List<Discount> findByDueDate(LocalDate dueDate);
    List<Discount> findByExternalId(String externalId);
    List<Discount> findByChannel(String channel);
    List<Discount> findByEffectiveDate(LocalDate effectiveDate);
}
