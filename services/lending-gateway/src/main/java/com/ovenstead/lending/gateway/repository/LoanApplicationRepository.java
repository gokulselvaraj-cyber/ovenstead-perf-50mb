package com.ovenstead.lending.gateway.repository;

import com.ovenstead.lending.gateway.domain.LoanApplication;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface LoanApplicationRepository {

    Optional<LoanApplication> findById(String id);

    LoanApplication save(LoanApplication value);

    List<LoanApplication> findByExpiryDate(LocalDate expiryDate);
    List<LoanApplication> findByDueDate(LocalDate dueDate);
    List<LoanApplication> findByAccountId(String accountId);
    List<LoanApplication> findByChannel(String channel);
    List<LoanApplication> findByBranchCode(String branchCode);
    List<LoanApplication> findByExternalId(String externalId);
    List<LoanApplication> findByProductCode(String productCode);
    List<LoanApplication> findByApprovedBy(String approvedBy);
    List<LoanApplication> findByReference(String reference);
    List<LoanApplication> findByEffectiveDate(LocalDate effectiveDate);
    List<LoanApplication> findByCustomerId(String customerId);
    List<LoanApplication> findByRiskBand(String riskBand);
    List<LoanApplication> findByReasonCode(String reasonCode);
    List<LoanApplication> findByCurrency(String currency);
    List<LoanApplication> findByStatus(String status);
    List<LoanApplication> findByNote(String note);
    List<LoanApplication> findByRegion(String region);
}
