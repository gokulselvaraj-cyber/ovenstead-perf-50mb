package com.ovenstead.documents.store4.repository;

import com.ovenstead.documents.store4.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByProductCode(String productCode);
    List<Document> findByReference(String reference);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByExternalId(String externalId);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByRegion(String region);
    List<Document> findByStatus(String status);
    List<Document> findByCurrency(String currency);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByBranchCode(String branchCode);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByNote(String note);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByChannel(String channel);
    List<Document> findByAccountId(String accountId);
}
