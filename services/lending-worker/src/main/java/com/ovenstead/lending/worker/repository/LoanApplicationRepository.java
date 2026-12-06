package com.ovenstead.lending.worker.repository;

import com.ovenstead.lending.worker.domain.LoanApplication;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanApplicationRepository {

    Optional<LoanApplication> findById(String id);

    LoanApplication save(LoanApplication value);

    List<LoanApplication> findByApprovedBy(String approvedBy);
    List<LoanApplication> findByEffectiveDate(LocalDate effectiveDate);
    List<LoanApplication> findByRegion(String region);
    List<LoanApplication> findByProductCode(String productCode);
    List<LoanApplication> findByReference(String reference);
    List<LoanApplication> findByStatus(String status);
    List<LoanApplication> findByCustomerId(String customerId);
    List<LoanApplication> findByDueDate(LocalDate dueDate);
    List<LoanApplication> findByNote(String note);
    List<LoanApplication> findByReasonCode(String reasonCode);
    List<LoanApplication> findByExpiryDate(LocalDate expiryDate);
    List<LoanApplication> findByCurrency(String currency);
    List<LoanApplication> findByChannel(String channel);
    List<LoanApplication> findByAccountId(String accountId);
    List<LoanApplication> findByRiskBand(String riskBand);
    List<LoanApplication> findByExternalId(String externalId);
    List<LoanApplication> findByBranchCode(String branchCode);
}
