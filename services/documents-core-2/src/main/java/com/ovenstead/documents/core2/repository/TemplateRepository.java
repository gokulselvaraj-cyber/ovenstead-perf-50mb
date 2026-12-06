package com.ovenstead.documents.core2.repository;

import com.ovenstead.documents.core2.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByNote(String note);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByRegion(String region);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByCurrency(String currency);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByStatus(String status);
    List<Template> findByProductCode(String productCode);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByAccountId(String accountId);
    List<Template> findByReference(String reference);
    List<Template> findByChannel(String channel);
    List<Template> findByExternalId(String externalId);
}
