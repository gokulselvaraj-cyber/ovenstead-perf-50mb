package com.ovenstead.disputes.store.repository;

import com.ovenstead.disputes.store.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByNote(String note);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByAccountId(String accountId);
}
