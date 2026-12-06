package com.ovenstead.pricing.jobs.repository;

import com.ovenstead.pricing.jobs.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByChannel(String channel);
}
