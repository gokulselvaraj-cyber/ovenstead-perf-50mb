package com.ovenstead.documents.gateway4.repository;

import com.ovenstead.documents.gateway4.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByStatus(String status);
    List<Signature> findByReference(String reference);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByChannel(String channel);
    List<Signature> findByRegion(String region);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByNote(String note);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
}
