package com.ovenstead.pricing.portal.repository;

import com.ovenstead.pricing.portal.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByRegion(String region);
}
