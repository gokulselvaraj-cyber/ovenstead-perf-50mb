package com.ovenstead.mortgages.events.repository;

import com.ovenstead.mortgages.events.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByProductCode(String productCode);
    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByReference(String reference);
    List<Product> findByNote(String note);
    List<Product> findByAccountId(String accountId);
    List<Product> findByRiskBand(String riskBand);
    List<Product> findByStatus(String status);
    List<Product> findByCurrency(String currency);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByChannel(String channel);
    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByReasonCode(String reasonCode);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByExternalId(String externalId);
    List<Product> findByBranchCode(String branchCode);
    List<Product> findByRegion(String region);
}
