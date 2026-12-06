package com.ovenstead.fx.rules4.repository;

import com.ovenstead.fx.rules4.domain.Confirmation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ConfirmationRepository {

    Optional<Confirmation> findById(String id);

    Confirmation save(Confirmation value);

    List<Confirmation> findByRiskBand(String riskBand);
    List<Confirmation> findByExternalId(String externalId);
    List<Confirmation> findByReference(String reference);
    List<Confirmation> findByProductCode(String productCode);
    List<Confirmation> findByStatus(String status);
    List<Confirmation> findByDueDate(LocalDate dueDate);
    List<Confirmation> findByExpiryDate(LocalDate expiryDate);
    List<Confirmation> findByAccountId(String accountId);
    List<Confirmation> findByBranchCode(String branchCode);
    List<Confirmation> findByApprovedBy(String approvedBy);
    List<Confirmation> findByNote(String note);
    List<Confirmation> findByChannel(String channel);
    List<Confirmation> findByEffectiveDate(LocalDate effectiveDate);
    List<Confirmation> findByCustomerId(String customerId);
    List<Confirmation> findByCurrency(String currency);
    List<Confirmation> findByRegion(String region);
    List<Confirmation> findByReasonCode(String reasonCode);
}
