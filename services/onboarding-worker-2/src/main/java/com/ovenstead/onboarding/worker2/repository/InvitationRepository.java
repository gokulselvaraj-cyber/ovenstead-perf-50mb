package com.ovenstead.onboarding.worker2.repository;

import com.ovenstead.onboarding.worker2.domain.Invitation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface InvitationRepository {

    Optional<Invitation> findById(String id);

    Invitation save(Invitation value);

    List<Invitation> findByExternalId(String externalId);
    List<Invitation> findByNote(String note);
    List<Invitation> findByCustomerId(String customerId);
    List<Invitation> findByEffectiveDate(LocalDate effectiveDate);
    List<Invitation> findByReference(String reference);
    List<Invitation> findByCurrency(String currency);
    List<Invitation> findByApprovedBy(String approvedBy);
    List<Invitation> findByDueDate(LocalDate dueDate);
    List<Invitation> findByProductCode(String productCode);
    List<Invitation> findByRegion(String region);
    List<Invitation> findByAccountId(String accountId);
    List<Invitation> findByRiskBand(String riskBand);
    List<Invitation> findByExpiryDate(LocalDate expiryDate);
    List<Invitation> findByStatus(String status);
    List<Invitation> findByReasonCode(String reasonCode);
    List<Invitation> findByBranchCode(String branchCode);
    List<Invitation> findByChannel(String channel);
}
