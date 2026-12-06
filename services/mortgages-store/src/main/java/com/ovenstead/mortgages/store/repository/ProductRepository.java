package com.ovenstead.mortgages.store.repository;

import com.ovenstead.mortgages.store.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByRiskBand(String riskBand);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByBranchCode(String branchCode);
    List<Product> findByRegion(String region);
    List<Product> findByCurrency(String currency);
    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByNote(String note);
    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByReference(String reference);
    List<Product> findByAccountId(String accountId);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByExternalId(String externalId);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByReasonCode(String reasonCode);
    List<Product> findByStatus(String status);
    List<Product> findByChannel(String channel);
    List<Product> findByProductCode(String productCode);
}
