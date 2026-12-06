package com.ovenstead.collections.adapter3.repository;

import com.ovenstead.collections.adapter3.domain.ContactAttempt;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ContactAttemptRepository {

    Optional<ContactAttempt> findById(String id);

    ContactAttempt save(ContactAttempt value);

    List<ContactAttempt> findByDueDate(LocalDate dueDate);
    List<ContactAttempt> findByRegion(String region);
    List<ContactAttempt> findByExpiryDate(LocalDate expiryDate);
    List<ContactAttempt> findByEffectiveDate(LocalDate effectiveDate);
    List<ContactAttempt> findByStatus(String status);
    List<ContactAttempt> findByApprovedBy(String approvedBy);
    List<ContactAttempt> findByNote(String note);
    List<ContactAttempt> findByExternalId(String externalId);
    List<ContactAttempt> findByProductCode(String productCode);
    List<ContactAttempt> findByCustomerId(String customerId);
    List<ContactAttempt> findByReasonCode(String reasonCode);
    List<ContactAttempt> findByChannel(String channel);
    List<ContactAttempt> findByReference(String reference);
    List<ContactAttempt> findByBranchCode(String branchCode);
    List<ContactAttempt> findByRiskBand(String riskBand);
    List<ContactAttempt> findByAccountId(String accountId);
    List<ContactAttempt> findByCurrency(String currency);
}
