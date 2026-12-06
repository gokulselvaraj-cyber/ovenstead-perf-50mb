package com.ovenstead.documents.jobs2.repository;

import com.ovenstead.documents.jobs2.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByStatus(String status);
    List<Signature> findByChannel(String channel);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByReference(String reference);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByRegion(String region);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByNote(String note);
}
