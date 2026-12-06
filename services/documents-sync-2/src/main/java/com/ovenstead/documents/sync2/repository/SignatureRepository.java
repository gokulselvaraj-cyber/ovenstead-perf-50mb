package com.ovenstead.documents.sync2.repository;

import com.ovenstead.documents.sync2.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByReference(String reference);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByStatus(String status);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByRegion(String region);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByChannel(String channel);
    List<Signature> findByNote(String note);
}
