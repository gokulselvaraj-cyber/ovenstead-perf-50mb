package com.ovenstead.disputes.jobs5.repository;

import com.ovenstead.disputes.jobs5.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByRegion(String region);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByAccountId(String accountId);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByNote(String note);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByChannel(String channel);
}
