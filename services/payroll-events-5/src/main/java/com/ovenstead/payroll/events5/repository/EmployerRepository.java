package com.ovenstead.payroll.events5.repository;

import com.ovenstead.payroll.events5.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByCurrency(String currency);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByExternalId(String externalId);
    List<Employer> findByRegion(String region);
    List<Employer> findByChannel(String channel);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByStatus(String status);
    List<Employer> findByReference(String reference);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByNote(String note);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByDueDate(LocalDate dueDate);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByProductCode(String productCode);
}
