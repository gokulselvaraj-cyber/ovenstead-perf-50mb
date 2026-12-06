package com.ovenstead.mortgages.events.repository;

import com.ovenstead.mortgages.events.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByProductCode(String productCode);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByReference(String reference);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
}
