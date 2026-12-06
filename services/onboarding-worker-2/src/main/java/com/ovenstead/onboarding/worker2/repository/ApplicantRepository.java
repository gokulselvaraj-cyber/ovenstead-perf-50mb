package com.ovenstead.onboarding.worker2.repository;

import com.ovenstead.onboarding.worker2.domain.Applicant;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ApplicantRepository {

    Optional<Applicant> findById(String id);

    Applicant save(Applicant value);

    List<Applicant> findByNote(String note);
    List<Applicant> findByChannel(String channel);
    List<Applicant> findByExternalId(String externalId);
    List<Applicant> findByExpiryDate(LocalDate expiryDate);
    List<Applicant> findByDueDate(LocalDate dueDate);
    List<Applicant> findByAccountId(String accountId);
    List<Applicant> findByBranchCode(String branchCode);
    List<Applicant> findByStatus(String status);
    List<Applicant> findByRiskBand(String riskBand);
    List<Applicant> findByApprovedBy(String approvedBy);
    List<Applicant> findByEffectiveDate(LocalDate effectiveDate);
    List<Applicant> findByCurrency(String currency);
    List<Applicant> findByCustomerId(String customerId);
    List<Applicant> findByProductCode(String productCode);
    List<Applicant> findByReasonCode(String reasonCode);
    List<Applicant> findByRegion(String region);
    List<Applicant> findByReference(String reference);
}
