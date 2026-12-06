package com.ovenstead.documents.core3.repository;

import com.ovenstead.documents.core3.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByRegion(String region);
    List<Template> findByStatus(String status);
    List<Template> findByProductCode(String productCode);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByReference(String reference);
    List<Template> findByChannel(String channel);
    List<Template> findByAccountId(String accountId);
    List<Template> findByCurrency(String currency);
    List<Template> findByNote(String note);
    List<Template> findByExternalId(String externalId);
    List<Template> findByReasonCode(String reasonCode);
}
