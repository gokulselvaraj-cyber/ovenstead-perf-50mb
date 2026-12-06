package com.ovenstead.documents.worker2.repository;

import com.ovenstead.documents.worker2.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByExternalId(String externalId);
    List<Signature> findByChannel(String channel);
    List<Signature> findByRegion(String region);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByReference(String reference);
    List<Signature> findByNote(String note);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByStatus(String status);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
}
