package com.ovenstead.lending.gateway.repository;

import com.ovenstead.lending.gateway.domain.Arrangement;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ArrangementRepository {

    Optional<Arrangement> findById(String id);

    Arrangement save(Arrangement value);

    List<Arrangement> findByNote(String note);
    List<Arrangement> findByBranchCode(String branchCode);
    List<Arrangement> findByReasonCode(String reasonCode);
    List<Arrangement> findByStatus(String status);
    List<Arrangement> findByCustomerId(String customerId);
    List<Arrangement> findByAccountId(String accountId);
    List<Arrangement> findByApprovedBy(String approvedBy);
    List<Arrangement> findByRegion(String region);
    List<Arrangement> findByExternalId(String externalId);
    List<Arrangement> findByCurrency(String currency);
    List<Arrangement> findByDueDate(LocalDate dueDate);
    List<Arrangement> findByExpiryDate(LocalDate expiryDate);
    List<Arrangement> findByProductCode(String productCode);
    List<Arrangement> findByChannel(String channel);
    List<Arrangement> findByRiskBand(String riskBand);
    List<Arrangement> findByReference(String reference);
    List<Arrangement> findByEffectiveDate(LocalDate effectiveDate);
}
