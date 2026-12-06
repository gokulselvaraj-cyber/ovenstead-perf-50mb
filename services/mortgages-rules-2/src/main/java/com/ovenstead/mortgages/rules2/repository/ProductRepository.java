package com.ovenstead.mortgages.rules2.repository;

import com.ovenstead.mortgages.rules2.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByNote(String note);
    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByStatus(String status);
    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByRiskBand(String riskBand);
    List<Product> findByReference(String reference);
    List<Product> findByRegion(String region);
    List<Product> findByReasonCode(String reasonCode);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByChannel(String channel);
    List<Product> findByExternalId(String externalId);
    List<Product> findByBranchCode(String branchCode);
    List<Product> findByCurrency(String currency);
    List<Product> findByAccountId(String accountId);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByProductCode(String productCode);
}
