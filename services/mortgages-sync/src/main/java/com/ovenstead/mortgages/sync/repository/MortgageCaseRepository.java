package com.ovenstead.mortgages.sync.repository;

import com.ovenstead.mortgages.sync.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByReference(String reference);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByProductCode(String productCode);
    List<MortgageCase> findByNote(String note);
}
