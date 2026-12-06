package com.ovenstead.payroll.jobs.repository;

import com.ovenstead.payroll.jobs.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByRegion(String region);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByExternalId(String externalId);
    List<Employer> findByChannel(String channel);
    List<Employer> findByStatus(String status);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByDueDate(LocalDate dueDate);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByProductCode(String productCode);
    List<Employer> findByReference(String reference);
    List<Employer> findByNote(String note);
    List<Employer> findByCurrency(String currency);
}
