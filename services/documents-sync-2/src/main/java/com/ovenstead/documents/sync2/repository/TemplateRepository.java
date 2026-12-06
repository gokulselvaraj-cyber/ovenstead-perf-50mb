package com.ovenstead.documents.sync2.repository;

import com.ovenstead.documents.sync2.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByNote(String note);
    List<Template> findByRegion(String region);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByChannel(String channel);
    List<Template> findByExternalId(String externalId);
    List<Template> findByReference(String reference);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByCurrency(String currency);
    List<Template> findByAccountId(String accountId);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByStatus(String status);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByProductCode(String productCode);
}
