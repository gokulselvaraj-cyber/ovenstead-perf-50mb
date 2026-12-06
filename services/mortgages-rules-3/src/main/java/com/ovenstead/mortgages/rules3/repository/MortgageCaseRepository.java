package com.ovenstead.mortgages.rules3.repository;

import com.ovenstead.mortgages.rules3.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByReference(String reference);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByProductCode(String productCode);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByReasonCode(String reasonCode);
}
