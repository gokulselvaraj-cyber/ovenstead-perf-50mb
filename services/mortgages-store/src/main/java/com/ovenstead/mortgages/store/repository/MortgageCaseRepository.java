package com.ovenstead.mortgages.store.repository;

import com.ovenstead.mortgages.store.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByReference(String reference);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByProductCode(String productCode);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
}
