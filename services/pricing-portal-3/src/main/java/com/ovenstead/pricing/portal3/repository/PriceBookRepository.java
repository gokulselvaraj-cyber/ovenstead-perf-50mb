package com.ovenstead.pricing.portal3.repository;

import com.ovenstead.pricing.portal3.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByReference(String reference);
}
