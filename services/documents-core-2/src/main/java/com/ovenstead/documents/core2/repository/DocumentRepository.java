package com.ovenstead.documents.core2.repository;

import com.ovenstead.documents.core2.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByRegion(String region);
    List<Document> findByNote(String note);
    List<Document> findByAccountId(String accountId);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByBranchCode(String branchCode);
    List<Document> findByExternalId(String externalId);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByCurrency(String currency);
    List<Document> findByProductCode(String productCode);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByChannel(String channel);
    List<Document> findByReference(String reference);
    List<Document> findByStatus(String status);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByApprovedBy(String approvedBy);
}
