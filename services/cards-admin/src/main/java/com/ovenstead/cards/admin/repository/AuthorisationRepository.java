package com.ovenstead.cards.admin.repository;

import com.ovenstead.cards.admin.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByReference(String reference);
    List<Authorisation> findByCustomerId(String customerId);
    List<Authorisation> findByReasonCode(String reasonCode);
    List<Authorisation> findByApprovedBy(String approvedBy);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByAccountId(String accountId);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
}
