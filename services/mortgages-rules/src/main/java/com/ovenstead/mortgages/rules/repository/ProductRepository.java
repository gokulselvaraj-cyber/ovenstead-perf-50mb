package com.ovenstead.mortgages.rules.repository;

import com.ovenstead.mortgages.rules.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByReference(String reference);
    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByCurrency(String currency);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByNote(String note);
    List<Product> findByStatus(String status);
    List<Product> findByReasonCode(String reasonCode);
    List<Product> findByAccountId(String accountId);
    List<Product> findByChannel(String channel);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByRiskBand(String riskBand);
    List<Product> findByProductCode(String productCode);
    List<Product> findByBranchCode(String branchCode);
    List<Product> findByExternalId(String externalId);
    List<Product> findByRegion(String region);
}
