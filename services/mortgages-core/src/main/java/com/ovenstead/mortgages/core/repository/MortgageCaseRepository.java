package com.ovenstead.mortgages.core.repository;

import com.ovenstead.mortgages.core.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByReference(String reference);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByProductCode(String productCode);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByCurrency(String currency);
}
