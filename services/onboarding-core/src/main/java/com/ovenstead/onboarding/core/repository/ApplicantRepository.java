package com.ovenstead.onboarding.core.repository;

import com.ovenstead.onboarding.core.domain.Applicant;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ApplicantRepository {

    Optional<Applicant> findById(String id);

    Applicant save(Applicant value);

    List<Applicant> findByReasonCode(String reasonCode);
    List<Applicant> findByCurrency(String currency);
    List<Applicant> findByRegion(String region);
    List<Applicant> findByProductCode(String productCode);
    List<Applicant> findByNote(String note);
    List<Applicant> findByExternalId(String externalId);
    List<Applicant> findByStatus(String status);
    List<Applicant> findByChannel(String channel);
    List<Applicant> findByRiskBand(String riskBand);
    List<Applicant> findByAccountId(String accountId);
    List<Applicant> findByReference(String reference);
    List<Applicant> findByDueDate(LocalDate dueDate);
    List<Applicant> findByEffectiveDate(LocalDate effectiveDate);
    List<Applicant> findByCustomerId(String customerId);
    List<Applicant> findByBranchCode(String branchCode);
    List<Applicant> findByApprovedBy(String approvedBy);
    List<Applicant> findByExpiryDate(LocalDate expiryDate);
}
