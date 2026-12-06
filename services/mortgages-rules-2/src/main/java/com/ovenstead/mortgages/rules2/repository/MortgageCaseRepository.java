package com.ovenstead.mortgages.rules2.repository;

import com.ovenstead.mortgages.rules2.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByProductCode(String productCode);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByReference(String reference);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByBranchCode(String branchCode);
}
