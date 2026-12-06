package com.ovenstead.documents.sync3.repository;

import com.ovenstead.documents.sync3.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByCurrency(String currency);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByChannel(String channel);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByReference(String reference);
    List<Signature> findByNote(String note);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByStatus(String status);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByRiskBand(String riskBand);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByRegion(String region);
    List<Signature> findByAccountId(String accountId);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByExternalId(String externalId);
}
