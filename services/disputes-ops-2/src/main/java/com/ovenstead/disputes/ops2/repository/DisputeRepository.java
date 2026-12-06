package com.ovenstead.disputes.ops2.repository;

import com.ovenstead.disputes.ops2.domain.Dispute;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DisputeRepository {

    Optional<Dispute> findById(String id);

    Dispute save(Dispute value);

    List<Dispute> findByReference(String reference);
    List<Dispute> findByAccountId(String accountId);
    List<Dispute> findByEffectiveDate(LocalDate effectiveDate);
    List<Dispute> findByExpiryDate(LocalDate expiryDate);
    List<Dispute> findByCustomerId(String customerId);
    List<Dispute> findByProductCode(String productCode);
    List<Dispute> findByNote(String note);
    List<Dispute> findByRegion(String region);
    List<Dispute> findByCurrency(String currency);
    List<Dispute> findByApprovedBy(String approvedBy);
    List<Dispute> findByDueDate(LocalDate dueDate);
    List<Dispute> findByExternalId(String externalId);
    List<Dispute> findByRiskBand(String riskBand);
    List<Dispute> findByChannel(String channel);
    List<Dispute> findByBranchCode(String branchCode);
    List<Dispute> findByStatus(String status);
    List<Dispute> findByReasonCode(String reasonCode);
}
