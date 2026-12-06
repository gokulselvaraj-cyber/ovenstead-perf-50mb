package com.ovenstead.documents.api.repository;

import com.ovenstead.documents.api.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByRegion(String region);
    List<Template> findByExternalId(String externalId);
    List<Template> findByStatus(String status);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByAccountId(String accountId);
    List<Template> findByProductCode(String productCode);
    List<Template> findByChannel(String channel);
    List<Template> findByNote(String note);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByCurrency(String currency);
    List<Template> findByReference(String reference);
}
