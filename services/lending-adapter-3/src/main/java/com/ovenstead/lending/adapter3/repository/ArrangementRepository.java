package com.ovenstead.lending.adapter3.repository;

import com.ovenstead.lending.adapter3.domain.Arrangement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrangementRepository {

    Optional<Arrangement> findById(String id);

    Arrangement save(Arrangement value);

    List<Arrangement> findByReasonCode(String reasonCode);
    List<Arrangement> findByNote(String note);
    List<Arrangement> findByStatus(String status);
    List<Arrangement> findByAccountId(String accountId);
    List<Arrangement> findByExternalId(String externalId);
    List<Arrangement> findByCustomerId(String customerId);
    List<Arrangement> findByExpiryDate(LocalDate expiryDate);
    List<Arrangement> findByProductCode(String productCode);
    List<Arrangement> findByApprovedBy(String approvedBy);
    List<Arrangement> findByDueDate(LocalDate dueDate);
    List<Arrangement> findByBranchCode(String branchCode);
    List<Arrangement> findByRiskBand(String riskBand);
    List<Arrangement> findByEffectiveDate(LocalDate effectiveDate);
    List<Arrangement> findByReference(String reference);
    List<Arrangement> findByRegion(String region);
    List<Arrangement> findByCurrency(String currency);
    List<Arrangement> findByChannel(String channel);
}
