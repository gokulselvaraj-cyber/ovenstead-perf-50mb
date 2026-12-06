package com.ovenstead.mortgages.gateway.repository;

import com.ovenstead.mortgages.gateway.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByCurrency(String currency);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByChannel(String channel);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByAccountId(String accountId);
    List<Product> findByNote(String note);
    List<Product> findByRiskBand(String riskBand);
    List<Product> findByBranchCode(String branchCode);
    List<Product> findByProductCode(String productCode);
    List<Product> findByReasonCode(String reasonCode);
    List<Product> findByRegion(String region);
    List<Product> findByReference(String reference);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByStatus(String status);
    List<Product> findByExternalId(String externalId);
}
