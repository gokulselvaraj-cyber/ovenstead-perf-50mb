package com.ovenstead.fx.events.repository;

import com.ovenstead.fx.events.domain.Confirmation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ConfirmationRepository {

    Optional<Confirmation> findById(String id);

    Confirmation save(Confirmation value);

    List<Confirmation> findByCurrency(String currency);
    List<Confirmation> findByBranchCode(String branchCode);
    List<Confirmation> findByChannel(String channel);
    List<Confirmation> findByExpiryDate(LocalDate expiryDate);
    List<Confirmation> findByCustomerId(String customerId);
    List<Confirmation> findByRiskBand(String riskBand);
    List<Confirmation> findByReasonCode(String reasonCode);
    List<Confirmation> findByNote(String note);
    List<Confirmation> findByProductCode(String productCode);
    List<Confirmation> findByStatus(String status);
    List<Confirmation> findByReference(String reference);
    List<Confirmation> findByApprovedBy(String approvedBy);
    List<Confirmation> findByEffectiveDate(LocalDate effectiveDate);
    List<Confirmation> findByRegion(String region);
    List<Confirmation> findByAccountId(String accountId);
    List<Confirmation> findByExternalId(String externalId);
    List<Confirmation> findByDueDate(LocalDate dueDate);
}
