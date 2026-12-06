package com.ovenstead.pricing.gateway2.repository;

import com.ovenstead.pricing.gateway2.domain.PriceBook;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PriceBookRepository {

    Optional<PriceBook> findById(String id);

    PriceBook save(PriceBook value);

    List<PriceBook> findByAccountId(String accountId);
    List<PriceBook> findByRiskBand(String riskBand);
    List<PriceBook> findByExternalId(String externalId);
    List<PriceBook> findByExpiryDate(LocalDate expiryDate);
    List<PriceBook> findByProductCode(String productCode);
    List<PriceBook> findByNote(String note);
    List<PriceBook> findByStatus(String status);
    List<PriceBook> findByRegion(String region);
    List<PriceBook> findByBranchCode(String branchCode);
    List<PriceBook> findByReference(String reference);
    List<PriceBook> findByEffectiveDate(LocalDate effectiveDate);
    List<PriceBook> findByReasonCode(String reasonCode);
    List<PriceBook> findByApprovedBy(String approvedBy);
    List<PriceBook> findByChannel(String channel);
    List<PriceBook> findByCurrency(String currency);
    List<PriceBook> findByDueDate(LocalDate dueDate);
    List<PriceBook> findByCustomerId(String customerId);
}
