package com.ovenstead.pricing.adapter2.repository;

import com.ovenstead.pricing.adapter2.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByAccountId(String accountId);
}
