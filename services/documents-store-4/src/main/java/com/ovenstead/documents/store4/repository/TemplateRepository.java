package com.ovenstead.documents.store4.repository;

import com.ovenstead.documents.store4.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByAccountId(String accountId);
    List<Template> findByStatus(String status);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByReference(String reference);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByChannel(String channel);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByNote(String note);
    List<Template> findByCurrency(String currency);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByRegion(String region);
    List<Template> findByExternalId(String externalId);
    List<Template> findByProductCode(String productCode);
}
