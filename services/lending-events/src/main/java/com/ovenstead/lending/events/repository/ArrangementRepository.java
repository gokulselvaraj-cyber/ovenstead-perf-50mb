package com.ovenstead.lending.events.repository;

import com.ovenstead.lending.events.domain.Arrangement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrangementRepository {

    Optional<Arrangement> findById(String id);

    Arrangement save(Arrangement value);

    List<Arrangement> findByExternalId(String externalId);
    List<Arrangement> findByChannel(String channel);
    List<Arrangement> findByRiskBand(String riskBand);
    List<Arrangement> findByNote(String note);
    List<Arrangement> findByProductCode(String productCode);
    List<Arrangement> findByDueDate(LocalDate dueDate);
    List<Arrangement> findByEffectiveDate(LocalDate effectiveDate);
    List<Arrangement> findByReasonCode(String reasonCode);
    List<Arrangement> findByCurrency(String currency);
    List<Arrangement> findByApprovedBy(String approvedBy);
    List<Arrangement> findByCustomerId(String customerId);
    List<Arrangement> findByBranchCode(String branchCode);
    List<Arrangement> findByStatus(String status);
    List<Arrangement> findByExpiryDate(LocalDate expiryDate);
    List<Arrangement> findByRegion(String region);
    List<Arrangement> findByAccountId(String accountId);
    List<Arrangement> findByReference(String reference);
}
