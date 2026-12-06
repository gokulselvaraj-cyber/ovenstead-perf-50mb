package com.ovenstead.payroll.api3.repository;

import com.ovenstead.payroll.api3.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByChannel(String channel);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByStatus(String status);
    List<Employer> findByNote(String note);
    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByExternalId(String externalId);
    List<Employer> findByProductCode(String productCode);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByReference(String reference);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByRegion(String region);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByDueDate(LocalDate dueDate);
    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByCurrency(String currency);
}
