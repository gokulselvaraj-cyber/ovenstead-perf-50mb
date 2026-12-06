package com.ovenstead.documents.jobs.repository;

import com.ovenstead.documents.jobs.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByExternalId(String externalId);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByChannel(String channel);
    List<Template> findByProductCode(String productCode);
    List<Template> findByCurrency(String currency);
    List<Template> findByAccountId(String accountId);
    List<Template> findByRegion(String region);
    List<Template> findByNote(String note);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByStatus(String status);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByReference(String reference);
}
