package com.ovenstead.documents.store3.repository;

import com.ovenstead.documents.store3.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByStatus(String status);
    List<Document> findByProductCode(String productCode);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByCustomerId(String customerId);
    List<Document> findByNote(String note);
    List<Document> findByChannel(String channel);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByReference(String reference);
    List<Document> findByExternalId(String externalId);
    List<Document> findByCurrency(String currency);
    List<Document> findByBranchCode(String branchCode);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByRegion(String region);
    List<Document> findByAccountId(String accountId);
    List<Document> findByRiskBand(String riskBand);
}
