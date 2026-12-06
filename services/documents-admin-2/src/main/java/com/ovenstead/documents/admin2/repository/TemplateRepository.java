package com.ovenstead.documents.admin2.repository;

import com.ovenstead.documents.admin2.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByStatus(String status);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByNote(String note);
    List<Template> findByReference(String reference);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByAccountId(String accountId);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByCurrency(String currency);
    List<Template> findByExternalId(String externalId);
    List<Template> findByProductCode(String productCode);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByChannel(String channel);
    List<Template> findByRegion(String region);
}
