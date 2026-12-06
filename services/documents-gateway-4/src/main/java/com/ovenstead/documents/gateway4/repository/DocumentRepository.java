package com.ovenstead.documents.gateway4.repository;

import com.ovenstead.documents.gateway4.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByBranchCode(String branchCode);
    List<Document> findByChannel(String channel);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByStatus(String status);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByProductCode(String productCode);
    List<Document> findByReference(String reference);
    List<Document> findByRegion(String region);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByAccountId(String accountId);
    List<Document> findByExternalId(String externalId);
    List<Document> findByCurrency(String currency);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByNote(String note);
    List<Document> findByDueDate(LocalDate dueDate);
}
