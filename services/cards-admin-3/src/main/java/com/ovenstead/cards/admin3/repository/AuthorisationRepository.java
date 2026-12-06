package com.ovenstead.cards.admin3.repository;

import com.ovenstead.cards.admin3.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByReasonCode(String reasonCode);
    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByCustomerId(String customerId);
    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByAccountId(String accountId);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByApprovedBy(String approvedBy);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByReference(String reference);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByCurrency(String currency);
}
