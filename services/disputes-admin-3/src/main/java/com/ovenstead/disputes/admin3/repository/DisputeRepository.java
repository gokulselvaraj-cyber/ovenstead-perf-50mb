package com.ovenstead.disputes.admin3.repository;

import com.ovenstead.disputes.admin3.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByNote(String note);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByAccountId(String accountId);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByReference(String reference);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByReasonCode(String reasonCode);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByChannel(String channel);
}
