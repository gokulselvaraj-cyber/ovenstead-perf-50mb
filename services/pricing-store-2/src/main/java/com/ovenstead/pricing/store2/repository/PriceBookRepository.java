package com.ovenstead.pricing.store2.repository;

import com.ovenstead.pricing.store2.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByCurrency(String currency);
}
