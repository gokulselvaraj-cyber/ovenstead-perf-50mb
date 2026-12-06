package com.ovenstead.documents.store4.repository;

import com.ovenstead.documents.store4.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByStatus(String status);
    List<Signature> findByNote(String note);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByRegion(String region);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByChannel(String channel);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByReference(String reference);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
}
