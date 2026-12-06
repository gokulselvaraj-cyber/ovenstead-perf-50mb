package com.ovenstead.payroll.admin4.repository;

import com.ovenstead.payroll.admin4.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByCurrency(String currency);
    List<Employer> findByStatus(String status);
    List<Employer> findByRegion(String region);
    List<Employer> findByChannel(String channel);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByExternalId(String externalId);
    List<Employer> findByReference(String reference);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByProductCode(String productCode);
    List<Employer> findByDueDate(LocalDate dueDate);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByNote(String note);
}
