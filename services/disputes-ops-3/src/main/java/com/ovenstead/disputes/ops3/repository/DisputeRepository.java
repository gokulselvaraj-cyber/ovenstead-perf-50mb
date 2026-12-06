package com.ovenstead.disputes.ops3.repository;

import com.ovenstead.disputes.ops3.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByNote(String note);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByAccountId(String accountId);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByRiskBand(String riskBand);
}
