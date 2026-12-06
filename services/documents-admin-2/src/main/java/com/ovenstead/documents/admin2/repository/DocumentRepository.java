package com.ovenstead.documents.admin2.repository;

import com.ovenstead.documents.admin2.domain.Document;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DocumentRepository {

    Optional<Document> findById(String id);

    Document save(Document value);

    List<Document> findByAccountId(String accountId);
    List<Document> findByRegion(String region);
    List<Document> findByNote(String note);
    List<Document> findByReasonCode(String reasonCode);
    List<Document> findByEffectiveDate(LocalDate effectiveDate);
    List<Document> findByBranchCode(String branchCode);
    List<Document> findByStatus(String status);
    List<Document> findByApprovedBy(String approvedBy);
    List<Document> findByDueDate(LocalDate dueDate);
    List<Document> findByReference(String reference);
    List<Document> findByProductCode(String productCode);
    List<Document> findByCurrency(String currency);
    List<Document> findByChannel(String channel);
    List<Document> findByRiskBand(String riskBand);
    List<Document> findByExpiryDate(LocalDate expiryDate);
    List<Document> findByExternalId(String externalId);
    List<Document> findByCustomerId(String customerId);
}
