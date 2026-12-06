package com.ovenstead.payroll.gateway2.repository;

import com.ovenstead.payroll.gateway2.domain.Employer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EmployerRepository {

    Optional<Employer> findById(String id);

    Employer save(Employer value);

    List<Employer> findByApprovedBy(String approvedBy);
    List<Employer> findByExpiryDate(LocalDate expiryDate);
    List<Employer> findByStatus(String status);
    List<Employer> findByReasonCode(String reasonCode);
    List<Employer> findByProductCode(String productCode);
    List<Employer> findByNote(String note);
    List<Employer> findByExternalId(String externalId);
    List<Employer> findByDueDate(LocalDate dueDate);
    List<Employer> findByCurrency(String currency);
    List<Employer> findByCustomerId(String customerId);
    List<Employer> findByBranchCode(String branchCode);
    List<Employer> findByReference(String reference);
    List<Employer> findByRiskBand(String riskBand);
    List<Employer> findByChannel(String channel);
    List<Employer> findByAccountId(String accountId);
    List<Employer> findByEffectiveDate(LocalDate effectiveDate);
    List<Employer> findByRegion(String region);
}
