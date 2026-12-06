package com.ovenstead.payroll.ops.repository;

import com.ovenstead.payroll.ops.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByExternalId(String externalId);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByDueDate(LocalDate dueDate);
    List<Employer> findByNote(String note);
    List<Employer> findByReference(String reference);
    List<Employer> findByRegion(String region);
    List<Employer> findByProductCode(String productCode);
    List<Employer> findByStatus(String status);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByCurrency(String currency);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByChannel(String channel);
}
