package com.ovenstead.onboarding.events.repository;

import com.ovenstead.onboarding.events.domain.Invitation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvitationRepository {

    Optional<Invitation> findById(String id);

    Invitation save(Invitation value);

    List<Invitation> findByReasonCode(String reasonCode);
    List<Invitation> findByNote(String note);
    List<Invitation> findByCustomerId(String customerId);
    List<Invitation> findByApprovedBy(String approvedBy);
    List<Invitation> findByExpiryDate(LocalDate expiryDate);
    List<Invitation> findByRegion(String region);
    List<Invitation> findByAccountId(String accountId);
    List<Invitation> findByBranchCode(String branchCode);
    List<Invitation> findByChannel(String channel);
    List<Invitation> findByRiskBand(String riskBand);
    List<Invitation> findByCurrency(String currency);
    List<Invitation> findByDueDate(LocalDate dueDate);
    List<Invitation> findByExternalId(String externalId);
    List<Invitation> findByStatus(String status);
    List<Invitation> findByReference(String reference);
    List<Invitation> findByEffectiveDate(LocalDate effectiveDate);
    List<Invitation> findByProductCode(String productCode);
}
