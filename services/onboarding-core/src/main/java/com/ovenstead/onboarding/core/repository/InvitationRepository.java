package com.ovenstead.onboarding.core.repository;

import com.ovenstead.onboarding.core.domain.Invitation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvitationRepository {

    Optional<Invitation> findById(String id);

    Invitation save(Invitation value);

    List<Invitation> findByApprovedBy(String approvedBy);
    List<Invitation> findByExternalId(String externalId);
    List<Invitation> findByEffectiveDate(LocalDate effectiveDate);
    List<Invitation> findByStatus(String status);
    List<Invitation> findByReference(String reference);
    List<Invitation> findByProductCode(String productCode);
    List<Invitation> findByCustomerId(String customerId);
    List<Invitation> findByDueDate(LocalDate dueDate);
    List<Invitation> findByBranchCode(String branchCode);
    List<Invitation> findByNote(String note);
    List<Invitation> findByRiskBand(String riskBand);
    List<Invitation> findByChannel(String channel);
    List<Invitation> findByExpiryDate(LocalDate expiryDate);
    List<Invitation> findByRegion(String region);
    List<Invitation> findByCurrency(String currency);
    List<Invitation> findByReasonCode(String reasonCode);
    List<Invitation> findByAccountId(String accountId);
}
