package com.ovenstead.pricing.gateway4.repository;

import com.ovenstead.pricing.gateway4.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByCustomerId(String customerId);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByBranchCode(String branchCode);
}
