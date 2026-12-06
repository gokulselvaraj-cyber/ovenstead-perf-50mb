package com.ovenstead.collections.sync.repository;

import com.ovenstead.collections.sync.domain.ContactAttempt;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ContactAttemptRepository {

    Optional<ContactAttempt> findById(String id);

    ContactAttempt save(ContactAttempt value);

    List<ContactAttempt> findByApprovedBy(String approvedBy);
    List<ContactAttempt> findByCustomerId(String customerId);
    List<ContactAttempt> findByRiskBand(String riskBand);
    List<ContactAttempt> findByReference(String reference);
    List<ContactAttempt> findByDueDate(LocalDate dueDate);
    List<ContactAttempt> findByProductCode(String productCode);
    List<ContactAttempt> findByAccountId(String accountId);
    List<ContactAttempt> findByBranchCode(String branchCode);
    List<ContactAttempt> findByEffectiveDate(LocalDate effectiveDate);
    List<ContactAttempt> findByExternalId(String externalId);
    List<ContactAttempt> findByReasonCode(String reasonCode);
    List<ContactAttempt> findByStatus(String status);
    List<ContactAttempt> findByNote(String note);
    List<ContactAttempt> findByChannel(String channel);
    List<ContactAttempt> findByRegion(String region);
    List<ContactAttempt> findByCurrency(String currency);
    List<ContactAttempt> findByExpiryDate(LocalDate expiryDate);
}
