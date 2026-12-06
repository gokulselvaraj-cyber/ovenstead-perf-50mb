package com.ovenstead.cards.ops.repository;

import com.ovenstead.cards.ops.domain.Authorisation;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AuthorisationRepository {

    Optional<Authorisation> findById(String id);

    Authorisation save(Authorisation value);

    List<Authorisation> findByEffectiveDate(LocalDate effectiveDate);
    List<Authorisation> findByApprovedBy(String approvedBy);
    List<Authorisation> findByAccountId(String accountId);
    List<Authorisation> findByStatus(String status);
    List<Authorisation> findByRegion(String region);
    List<Authorisation> findByNote(String note);
    List<Authorisation> findByBranchCode(String branchCode);
    List<Authorisation> findByChannel(String channel);
    List<Authorisation> findByCurrency(String currency);
    List<Authorisation> findByExternalId(String externalId);
    List<Authorisation> findByRiskBand(String riskBand);
    List<Authorisation> findByProductCode(String productCode);
    List<Authorisation> findByDueDate(LocalDate dueDate);
    List<Authorisation> findByReference(String reference);
    List<Authorisation> findByExpiryDate(LocalDate expiryDate);
    List<Authorisation> findByCustomerId(String customerId);
    List<Authorisation> findByReasonCode(String reasonCode);
}
