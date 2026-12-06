package com.ovenstead.disputes.gateway.repository;

import com.ovenstead.disputes.gateway.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByAccountId(String accountId);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByNote(String note);
    List<Dispute> findByExternalId(String externalId);
}
