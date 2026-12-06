package com.ovenstead.documents.api.repository;

import com.ovenstead.documents.api.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByReference(String reference);
    List<Signature> findByNote(String note);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByRegion(String region);
    List<Signature> findByStatus(String status);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByChannel(String channel);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByCustomerId(String customerId);
}
