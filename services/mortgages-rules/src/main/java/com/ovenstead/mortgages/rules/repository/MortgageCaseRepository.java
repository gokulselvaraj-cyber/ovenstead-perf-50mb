package com.ovenstead.mortgages.rules.repository;

import com.ovenstead.mortgages.rules.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByReference(String reference);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByProductCode(String productCode);
}
