package com.ovenstead.collections.admin3.repository;

import com.ovenstead.collections.admin3.domain.ContactAttempt;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ContactAttemptRepository {

    Optional<ContactAttempt> findById(String id);

    ContactAttempt save(ContactAttempt value);

    List<ContactAttempt> findByDueDate(LocalDate dueDate);
    List<ContactAttempt> findByProductCode(String productCode);
    List<ContactAttempt> findByApprovedBy(String approvedBy);
    List<ContactAttempt> findByReasonCode(String reasonCode);
    List<ContactAttempt> findByRiskBand(String riskBand);
    List<ContactAttempt> findByRegion(String region);
    List<ContactAttempt> findByExpiryDate(LocalDate expiryDate);
    List<ContactAttempt> findByBranchCode(String branchCode);
    List<ContactAttempt> findByReference(String reference);
    List<ContactAttempt> findByCurrency(String currency);
    List<ContactAttempt> findByEffectiveDate(LocalDate effectiveDate);
    List<ContactAttempt> findByStatus(String status);
    List<ContactAttempt> findByNote(String note);
    List<ContactAttempt> findByExternalId(String externalId);
    List<ContactAttempt> findByCustomerId(String customerId);
    List<ContactAttempt> findByAccountId(String accountId);
    List<ContactAttempt> findByChannel(String channel);
}
