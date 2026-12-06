package com.ovenstead.pricing.api3.repository;

import com.ovenstead.pricing.api3.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByAccountId(String accountId);
}
