package com.ovenstead.pricing.store.repository;

import com.ovenstead.pricing.store.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByCurrency(String currency);
}
