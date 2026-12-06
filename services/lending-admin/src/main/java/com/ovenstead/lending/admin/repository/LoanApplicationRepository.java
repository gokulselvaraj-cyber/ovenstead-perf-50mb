package com.ovenstead.lending.admin.repository;

import com.ovenstead.lending.admin.domain.LoanApplication;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanApplicationRepository {

    Optional<LoanApplication> findById(String id);

    LoanApplication save(LoanApplication value);

    List<LoanApplication> findByExpiryDate(LocalDate expiryDate);
    List<LoanApplication> findByRegion(String region);
    List<LoanApplication> findByChannel(String channel);
    List<LoanApplication> findByCurrency(String currency);
    List<LoanApplication> findByBranchCode(String branchCode);
    List<LoanApplication> findByReasonCode(String reasonCode);
    List<LoanApplication> findByProductCode(String productCode);
    List<LoanApplication> findByEffectiveDate(LocalDate effectiveDate);
    List<LoanApplication> findByReference(String reference);
    List<LoanApplication> findByCustomerId(String customerId);
    List<LoanApplication> findByStatus(String status);
    List<LoanApplication> findByApprovedBy(String approvedBy);
    List<LoanApplication> findByAccountId(String accountId);
    List<LoanApplication> findByExternalId(String externalId);
    List<LoanApplication> findByNote(String note);
    List<LoanApplication> findByRiskBand(String riskBand);
    List<LoanApplication> findByDueDate(LocalDate dueDate);
}
