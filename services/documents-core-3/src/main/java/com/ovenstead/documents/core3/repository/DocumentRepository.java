package com.ovenstead.documents.core3.repository;

import com.ovenstead.documents.core3.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByReference(String reference);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByBranchCode(String branchCode);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByExternalId(String externalId);
    List<Document> findByRegion(String region);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByCurrency(String currency);
    List<Document> findByAccountId(String accountId);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByStatus(String status);
    List<Document> findByNote(String note);
    List<Document> findByProductCode(String productCode);
    List<Document> findByChannel(String channel);
}
