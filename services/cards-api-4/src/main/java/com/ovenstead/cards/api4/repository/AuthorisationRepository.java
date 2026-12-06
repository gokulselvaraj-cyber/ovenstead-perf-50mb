package com.ovenstead.cards.api4.repository;

import com.ovenstead.cards.api4.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByCustomerId(String customerId);
    List<Authorisation> findByAccountId(String accountId);
    List<Authorisation> findByReasonCode(String reasonCode);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByReference(String reference);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByApprovedBy(String approvedBy);
}
