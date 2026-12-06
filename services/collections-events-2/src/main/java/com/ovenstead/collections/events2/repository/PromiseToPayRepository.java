package com.ovenstead.collections.events2.repository;

import com.ovenstead.collections.events2.domain.PromiseToPay;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromiseToPayRepository {

    Optional<PromiseToPay> findById(String id);

    PromiseToPay save(PromiseToPay value);

    List<PromiseToPay> findByApprovedBy(String approvedBy);
    List<PromiseToPay> findByDueDate(LocalDate dueDate);
    List<PromiseToPay> findByRiskBand(String riskBand);
    List<PromiseToPay> findByChannel(String channel);
    List<PromiseToPay> findByAccountId(String accountId);
    List<PromiseToPay> findByStatus(String status);
    List<PromiseToPay> findByRegion(String region);
    List<PromiseToPay> findByExpiryDate(LocalDate expiryDate);
    List<PromiseToPay> findByCustomerId(String customerId);
    List<PromiseToPay> findByProductCode(String productCode);
    List<PromiseToPay> findByReasonCode(String reasonCode);
    List<PromiseToPay> findByReference(String reference);
    List<PromiseToPay> findByBranchCode(String branchCode);
    List<PromiseToPay> findByExternalId(String externalId);
    List<PromiseToPay> findByCurrency(String currency);
    List<PromiseToPay> findByNote(String note);
    List<PromiseToPay> findByEffectiveDate(LocalDate effectiveDate);
}
