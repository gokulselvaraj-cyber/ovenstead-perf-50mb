package com.ovenstead.fx.worker3.repository;

import com.ovenstead.fx.worker3.domain.Confirmation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ConfirmationRepository {

    Optional<Confirmation> findById(String id);

    Confirmation save(Confirmation value);

    List<Confirmation> findByCurrency(String currency);
    List<Confirmation> findByReasonCode(String reasonCode);
    List<Confirmation> findByCustomerId(String customerId);
    List<Confirmation> findByExternalId(String externalId);
    List<Confirmation> findByRegion(String region);
    List<Confirmation> findByExpiryDate(LocalDate expiryDate);
    List<Confirmation> findByChannel(String channel);
    List<Confirmation> findByReference(String reference);
    List<Confirmation> findByNote(String note);
    List<Confirmation> findByProductCode(String productCode);
    List<Confirmation> findByBranchCode(String branchCode);
    List<Confirmation> findByRiskBand(String riskBand);
    List<Confirmation> findByApprovedBy(String approvedBy);
    List<Confirmation> findByStatus(String status);
    List<Confirmation> findByEffectiveDate(LocalDate effectiveDate);
    List<Confirmation> findByDueDate(LocalDate dueDate);
    List<Confirmation> findByAccountId(String accountId);
}
