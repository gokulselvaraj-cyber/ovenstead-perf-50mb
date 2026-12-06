package com.ovenstead.lending.worker.repository;

import com.ovenstead.lending.worker.domain.Arrangement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrangementRepository {

    Optional<Arrangement> findById(String id);

    Arrangement save(Arrangement value);

    List<Arrangement> findByProductCode(String productCode);
    List<Arrangement> findByDueDate(LocalDate dueDate);
    List<Arrangement> findByRiskBand(String riskBand);
    List<Arrangement> findByBranchCode(String branchCode);
    List<Arrangement> findByCustomerId(String customerId);
    List<Arrangement> findByChannel(String channel);
    List<Arrangement> findByExternalId(String externalId);
    List<Arrangement> findByReference(String reference);
    List<Arrangement> findByCurrency(String currency);
    List<Arrangement> findByReasonCode(String reasonCode);
    List<Arrangement> findByAccountId(String accountId);
    List<Arrangement> findByRegion(String region);
    List<Arrangement> findByStatus(String status);
    List<Arrangement> findByExpiryDate(LocalDate expiryDate);
    List<Arrangement> findByApprovedBy(String approvedBy);
    List<Arrangement> findByNote(String note);
    List<Arrangement> findByEffectiveDate(LocalDate effectiveDate);
}
