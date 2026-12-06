package com.ovenstead.payroll.gateway.repository;

import com.ovenstead.payroll.gateway.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByReference(String reference);
    List<Employer> findByCurrency(String currency);
    List<Employer> findByStatus(String status);
    List<Employer> findByChannel(String channel);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByProductCode(String productCode);
    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByExternalId(String externalId);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByNote(String note);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByDueDate(LocalDate dueDate);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByRegion(String region);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
}
