package com.ovenstead.collections.admin3.repository;

import com.ovenstead.collections.admin3.domain.PromiseToPay;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface PromiseToPayRepository {

    Optional<PromiseToPay> findById(String id);

    PromiseToPay save(PromiseToPay value);

    List<PromiseToPay> findByNote(String note);
    List<PromiseToPay> findByApprovedBy(String approvedBy);
    List<PromiseToPay> findByBranchCode(String branchCode);
    List<PromiseToPay> findByReference(String reference);
    List<PromiseToPay> findByProductCode(String productCode);
    List<PromiseToPay> findByExpiryDate(LocalDate expiryDate);
    List<PromiseToPay> findByCurrency(String currency);
    List<PromiseToPay> findByReasonCode(String reasonCode);
    List<PromiseToPay> findByRiskBand(String riskBand);
    List<PromiseToPay> findByEffectiveDate(LocalDate effectiveDate);
    List<PromiseToPay> findByAccountId(String accountId);
    List<PromiseToPay> findByExternalId(String externalId);
    List<PromiseToPay> findByStatus(String status);
    List<PromiseToPay> findByCustomerId(String customerId);
    List<PromiseToPay> findByChannel(String channel);
    List<PromiseToPay> findByRegion(String region);
    List<PromiseToPay> findByDueDate(LocalDate dueDate);
}
