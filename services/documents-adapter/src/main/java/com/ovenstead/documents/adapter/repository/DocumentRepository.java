package com.ovenstead.documents.adapter.repository;

import com.ovenstead.documents.adapter.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByStatus(String status);
    List<Document> findByReference(String reference);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByRegion(String region);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByExternalId(String externalId);
    List<Document> findByCurrency(String currency);
    List<Document> findByBranchCode(String branchCode);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByAccountId(String accountId);
    List<Document> findByNote(String note);
    List<Document> findByProductCode(String productCode);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByChannel(String channel);
    List<Document> findByReasonCode(String reasonCode);
}
