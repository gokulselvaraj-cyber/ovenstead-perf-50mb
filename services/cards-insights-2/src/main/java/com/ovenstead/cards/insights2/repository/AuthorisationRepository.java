package com.ovenstead.cards.insights2.repository;

import com.ovenstead.cards.insights2.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByReasonCode(String reasonCode);
    List<Authorisation> findByReference(String reference);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByAccountId(String accountId);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByApprovedBy(String approvedBy);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByCustomerId(String customerId);
}
