package com.ovenstead.documents.admin2.repository;

import com.ovenstead.documents.admin2.domain.Signature;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SignatureRepository {

    Optional<Signature> findById(String id);

    Signature save(Signature value);

    List<Signature> findByAccountId(String accountId);
    List<Signature> findByChannel(String channel);
    List<Signature> findByReasonCode(String reasonCode);
    List<Signature> findByReference(String reference);
    List<Signature> findByNote(String note);
    List<Signature> findByEffectiveDate(LocalDate effectiveDate);
    List<Signature> findByExpiryDate(LocalDate expiryDate);
    List<Signature> findByProductCode(String productCode);
    List<Signature> findByStatus(String status);
    List<Signature> findByCurrency(String currency);
    List<Signature> findByDueDate(LocalDate dueDate);
    List<Signature> findByApprovedBy(String approvedBy);
    List<Signature> findByRegion(String region);
    List<Signature> findByCustomerId(String customerId);
    List<Signature> findByBranchCode(String branchCode);
    List<Signature> findByExternalId(String externalId);
    List<Signature> findByRiskBand(String riskBand);
}
