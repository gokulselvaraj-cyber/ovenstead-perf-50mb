package com.ovenstead.disputes.sync2.repository;

import com.ovenstead.disputes.sync2.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByNote(String note);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByAccountId(String accountId);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByCurrency(String currency);
}
