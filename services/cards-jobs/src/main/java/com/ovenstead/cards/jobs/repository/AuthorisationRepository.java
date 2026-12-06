package com.ovenstead.cards.jobs.repository;

import com.ovenstead.cards.jobs.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByCustomerId(String customerId);
    List<Authorisation> findByAccountId(String accountId);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByApprovedBy(String approvedBy);
    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByReference(String reference);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByReasonCode(String reasonCode);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
}
