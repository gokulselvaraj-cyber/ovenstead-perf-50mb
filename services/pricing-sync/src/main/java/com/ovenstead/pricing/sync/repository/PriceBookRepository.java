package com.ovenstead.pricing.sync.repository;

import com.ovenstead.pricing.sync.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByRegion(String region);
}
