package com.ovenstead.collections.store2.repository;

import com.ovenstead.collections.store2.domain.PromiseToPay;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromiseToPayRepository {

    Optional<PromiseToPay> findById(String id);

    PromiseToPay save(PromiseToPay value);

    List<PromiseToPay> findByChannel(String channel);
    List<PromiseToPay> findByApprovedBy(String approvedBy);
    List<PromiseToPay> findByRiskBand(String riskBand);
    List<PromiseToPay> findByStatus(String status);
    List<PromiseToPay> findByNote(String note);
    List<PromiseToPay> findByRegion(String region);
    List<PromiseToPay> findByCustomerId(String customerId);
    List<PromiseToPay> findByExternalId(String externalId);
    List<PromiseToPay> findByReference(String reference);
    List<PromiseToPay> findByAccountId(String accountId);
    List<PromiseToPay> findByBranchCode(String branchCode);
    List<PromiseToPay> findByCurrency(String currency);
    List<PromiseToPay> findByEffectiveDate(LocalDate effectiveDate);
    List<PromiseToPay> findByExpiryDate(LocalDate expiryDate);
    List<PromiseToPay> findByReasonCode(String reasonCode);
    List<PromiseToPay> findByProductCode(String productCode);
    List<PromiseToPay> findByDueDate(LocalDate dueDate);
}
