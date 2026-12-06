package com.ovenstead.onboarding.adapter.repository;

import com.ovenstead.onboarding.adapter.domain.Applicant;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ApplicantRepository {

    Optional<Applicant> findById(String id);

    Applicant save(Applicant value);

    List<Applicant> findByReference(String reference);
    List<Applicant> findByEffectiveDate(LocalDate effectiveDate);
    List<Applicant> findByNote(String note);
    List<Applicant> findByDueDate(LocalDate dueDate);
    List<Applicant> findByAccountId(String accountId);
    List<Applicant> findByExpiryDate(LocalDate expiryDate);
    List<Applicant> findByCurrency(String currency);
    List<Applicant> findByRegion(String region);
    List<Applicant> findByExternalId(String externalId);
    List<Applicant> findByBranchCode(String branchCode);
    List<Applicant> findByProductCode(String productCode);
    List<Applicant> findByCustomerId(String customerId);
    List<Applicant> findByApprovedBy(String approvedBy);
    List<Applicant> findByChannel(String channel);
    List<Applicant> findByStatus(String status);
    List<Applicant> findByRiskBand(String riskBand);
    List<Applicant> findByReasonCode(String reasonCode);
}
