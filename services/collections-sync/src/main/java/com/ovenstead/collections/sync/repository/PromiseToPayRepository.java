package com.ovenstead.collections.sync.repository;

import com.ovenstead.collections.sync.domain.PromiseToPay;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromiseToPayRepository {

    Optional<PromiseToPay> findById(String id);

    PromiseToPay save(PromiseToPay value);

    List<PromiseToPay> findByReference(String reference);
    List<PromiseToPay> findByRegion(String region);
    List<PromiseToPay> findByDueDate(LocalDate dueDate);
    List<PromiseToPay> findByStatus(String status);
    List<PromiseToPay> findByAccountId(String accountId);
    List<PromiseToPay> findByCustomerId(String customerId);
    List<PromiseToPay> findByApprovedBy(String approvedBy);
    List<PromiseToPay> findByProductCode(String productCode);
    List<PromiseToPay> findByRiskBand(String riskBand);
    List<PromiseToPay> findByEffectiveDate(LocalDate effectiveDate);
    List<PromiseToPay> findByReasonCode(String reasonCode);
    List<PromiseToPay> findByNote(String note);
    List<PromiseToPay> findByCurrency(String currency);
    List<PromiseToPay> findByChannel(String channel);
    List<PromiseToPay> findByExternalId(String externalId);
    List<PromiseToPay> findByBranchCode(String branchCode);
    List<PromiseToPay> findByExpiryDate(LocalDate expiryDate);
}
