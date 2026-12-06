package com.ovenstead.onboarding.events4.repository;

import com.ovenstead.onboarding.events4.domain.Applicant;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ApplicantRepository {

    Optional<Applicant> findById(String id);

    Applicant save(Applicant value);

    List<Applicant> findByDueDate(LocalDate dueDate);
    List<Applicant> findByExternalId(String externalId);
    List<Applicant> findByReference(String reference);
    List<Applicant> findByEffectiveDate(LocalDate effectiveDate);
    List<Applicant> findByExpiryDate(LocalDate expiryDate);
    List<Applicant> findByBranchCode(String branchCode);
    List<Applicant> findByCurrency(String currency);
    List<Applicant> findByRegion(String region);
    List<Applicant> findByAccountId(String accountId);
    List<Applicant> findByChannel(String channel);
    List<Applicant> findByStatus(String status);
    List<Applicant> findByCustomerId(String customerId);
    List<Applicant> findByNote(String note);
    List<Applicant> findByReasonCode(String reasonCode);
    List<Applicant> findByProductCode(String productCode);
    List<Applicant> findByRiskBand(String riskBand);
    List<Applicant> findByApprovedBy(String approvedBy);
}
