package com.ovenstead.mortgages.gateway3.repository;

import com.ovenstead.mortgages.gateway3.domain.Product;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {

    Optional<Product> findById(String id);

    Product save(Product value);

    List<Product> findByEffectiveDate(LocalDate effectiveDate);
    List<Product> findByAccountId(String accountId);
    List<Product> findByRegion(String region);
    List<Product> findByApprovedBy(String approvedBy);
    List<Product> findByExpiryDate(LocalDate expiryDate);
    List<Product> findByRiskBand(String riskBand);
    List<Product> findByStatus(String status);
    List<Product> findByCurrency(String currency);
    List<Product> findByProductCode(String productCode);
    List<Product> findByReasonCode(String reasonCode);
    List<Product> findByDueDate(LocalDate dueDate);
    List<Product> findByNote(String note);
    List<Product> findByExternalId(String externalId);
    List<Product> findByCustomerId(String customerId);
    List<Product> findByReference(String reference);
    List<Product> findByBranchCode(String branchCode);
    List<Product> findByChannel(String channel);
}
