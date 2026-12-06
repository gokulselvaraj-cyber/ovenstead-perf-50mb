package com.ovenstead.documents.store3.repository;

import com.ovenstead.documents.store3.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByReference(String reference);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByStatus(String status);
    List<Signature> findByChannel(String channel);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByNote(String note);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByRegion(String region);
}
