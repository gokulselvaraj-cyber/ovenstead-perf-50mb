package com.ovenstead.disputes.portal2.repository;

import com.ovenstead.disputes.portal2.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByNote(String note);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByAccountId(String accountId);
}
