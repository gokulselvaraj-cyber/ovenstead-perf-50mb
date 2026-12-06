package com.ovenstead.fx.insights2.repository;

import com.ovenstead.fx.insights2.domain.Confirmation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ConfirmationRepository {

    Optional<Confirmation> findById(String id);

    Confirmation save(Confirmation value);

    List<Confirmation> findByApprovedBy(String approvedBy);
    List<Confirmation> findByExternalId(String externalId);
    List<Confirmation> findByRiskBand(String riskBand);
    List<Confirmation> findByCurrency(String currency);
    List<Confirmation> findByStatus(String status);
    List<Confirmation> findByExpiryDate(LocalDate expiryDate);
    List<Confirmation> findByAccountId(String accountId);
    List<Confirmation> findByChannel(String channel);
    List<Confirmation> findByReference(String reference);
    List<Confirmation> findByReasonCode(String reasonCode);
    List<Confirmation> findByBranchCode(String branchCode);
    List<Confirmation> findByProductCode(String productCode);
    List<Confirmation> findByEffectiveDate(LocalDate effectiveDate);
    List<Confirmation> findByDueDate(LocalDate dueDate);
    List<Confirmation> findByRegion(String region);
    List<Confirmation> findByNote(String note);
    List<Confirmation> findByCustomerId(String customerId);
}
