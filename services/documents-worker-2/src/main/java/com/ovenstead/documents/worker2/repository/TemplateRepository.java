package com.ovenstead.documents.worker2.repository;

import com.ovenstead.documents.worker2.domain.Template;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TemplateRepository {

    Optional<Template> findById(String id);

    Template save(Template value);

    List<Template> findByAccountId(String accountId);
    List<Template> findByCurrency(String currency);
    List<Template> findByExpiryDate(LocalDate expiryDate);
    List<Template> findByCustomerId(String customerId);
    List<Template> findByDueDate(LocalDate dueDate);
    List<Template> findByBranchCode(String branchCode);
    List<Template> findByProductCode(String productCode);
    List<Template> findByNote(String note);
    List<Template> findByChannel(String channel);
    List<Template> findByStatus(String status);
    List<Template> findByRiskBand(String riskBand);
    List<Template> findByApprovedBy(String approvedBy);
    List<Template> findByEffectiveDate(LocalDate effectiveDate);
    List<Template> findByReasonCode(String reasonCode);
    List<Template> findByReference(String reference);
    List<Template> findByExternalId(String externalId);
    List<Template> findByRegion(String region);
}
