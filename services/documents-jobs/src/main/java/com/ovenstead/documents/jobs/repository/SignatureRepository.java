package com.ovenstead.documents.jobs.repository;

import com.ovenstead.documents.jobs.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByChannel(String channel);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByReference(String reference);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByStatus(String status);
    List<Signature> findByNote(String note);
    List<Signature> findByRegion(String region);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByCustomerId(String customerId);
}
