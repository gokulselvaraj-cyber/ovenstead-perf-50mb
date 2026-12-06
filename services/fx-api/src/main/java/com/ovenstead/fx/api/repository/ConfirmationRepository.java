package com.ovenstead.fx.api.repository;

import com.ovenstead.fx.api.domain.Confirmation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ConfirmationRepository {

    Optional<Confirmation> findById(String id);

    Confirmation save(Confirmation value);

    List<Confirmation> findByBranchCode(String branchCode);
    List<Confirmation> findByChannel(String channel);
    List<Confirmation> findByCurrency(String currency);
    List<Confirmation> findByRiskBand(String riskBand);
    List<Confirmation> findByApprovedBy(String approvedBy);
    List<Confirmation> findByCustomerId(String customerId);
    List<Confirmation> findByProductCode(String productCode);
    List<Confirmation> findByNote(String note);
    List<Confirmation> findByDueDate(LocalDate dueDate);
    List<Confirmation> findByRegion(String region);
    List<Confirmation> findByReference(String reference);
    List<Confirmation> findByStatus(String status);
    List<Confirmation> findByExternalId(String externalId);
    List<Confirmation> findByEffectiveDate(LocalDate effectiveDate);
    List<Confirmation> findByReasonCode(String reasonCode);
    List<Confirmation> findByAccountId(String accountId);
    List<Confirmation> findByExpiryDate(LocalDate expiryDate);
}
