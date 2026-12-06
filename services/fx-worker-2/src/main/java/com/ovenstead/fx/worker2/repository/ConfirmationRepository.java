package com.ovenstead.fx.worker2.repository;

import com.ovenstead.fx.worker2.domain.Confirmation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ConfirmationRepository {

    Optional<Confirmation> findById(String id);

    Confirmation save(Confirmation value);

    List<Confirmation> findByStatus(String status);
    List<Confirmation> findByExpiryDate(LocalDate expiryDate);
    List<Confirmation> findByApprovedBy(String approvedBy);
    List<Confirmation> findByRiskBand(String riskBand);
    List<Confirmation> findByChannel(String channel);
    List<Confirmation> findByEffectiveDate(LocalDate effectiveDate);
    List<Confirmation> findByAccountId(String accountId);
    List<Confirmation> findByExternalId(String externalId);
    List<Confirmation> findByReasonCode(String reasonCode);
    List<Confirmation> findByNote(String note);
    List<Confirmation> findByProductCode(String productCode);
    List<Confirmation> findByRegion(String region);
    List<Confirmation> findByCustomerId(String customerId);
    List<Confirmation> findByBranchCode(String branchCode);
    List<Confirmation> findByDueDate(LocalDate dueDate);
    List<Confirmation> findByCurrency(String currency);
    List<Confirmation> findByReference(String reference);
}
