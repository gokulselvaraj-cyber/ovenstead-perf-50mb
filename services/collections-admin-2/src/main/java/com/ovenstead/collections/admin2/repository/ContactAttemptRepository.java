package com.ovenstead.collections.admin2.repository;

import com.ovenstead.collections.admin2.domain.ContactAttempt;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ContactAttemptRepository {

    Optional<ContactAttempt> findById(String id);

    ContactAttempt save(ContactAttempt value);

    List<ContactAttempt> findByRiskBand(String riskBand);
    List<ContactAttempt> findByReasonCode(String reasonCode);
    List<ContactAttempt> findByDueDate(LocalDate dueDate);
    List<ContactAttempt> findByAccountId(String accountId);
    List<ContactAttempt> findByEffectiveDate(LocalDate effectiveDate);
    List<ContactAttempt> findByExpiryDate(LocalDate expiryDate);
    List<ContactAttempt> findByRegion(String region);
    List<ContactAttempt> findByBranchCode(String branchCode);
    List<ContactAttempt> findByProductCode(String productCode);
    List<ContactAttempt> findByReference(String reference);
    List<ContactAttempt> findByApprovedBy(String approvedBy);
    List<ContactAttempt> findByStatus(String status);
    List<ContactAttempt> findByExternalId(String externalId);
    List<ContactAttempt> findByCustomerId(String customerId);
    List<ContactAttempt> findByCurrency(String currency);
    List<ContactAttempt> findByChannel(String channel);
    List<ContactAttempt> findByNote(String note);
}
