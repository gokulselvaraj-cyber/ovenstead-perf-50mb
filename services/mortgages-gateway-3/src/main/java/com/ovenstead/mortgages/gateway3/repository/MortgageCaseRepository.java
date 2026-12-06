package com.ovenstead.mortgages.gateway3.repository;

import com.ovenstead.mortgages.gateway3.domain.MortgageCase;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MortgageCaseRepository {

    Optional<MortgageCase> findById(String id);

    MortgageCase save(MortgageCase value);

    List<MortgageCase> findByExternalId(String externalId);
    List<MortgageCase> findByDueDate(LocalDate dueDate);
    List<MortgageCase> findByReasonCode(String reasonCode);
    List<MortgageCase> findByRegion(String region);
    List<MortgageCase> findByNote(String note);
    List<MortgageCase> findByStatus(String status);
    List<MortgageCase> findByCustomerId(String customerId);
    List<MortgageCase> findByCurrency(String currency);
    List<MortgageCase> findByApprovedBy(String approvedBy);
    List<MortgageCase> findByBranchCode(String branchCode);
    List<MortgageCase> findByRiskBand(String riskBand);
    List<MortgageCase> findByAccountId(String accountId);
    List<MortgageCase> findByEffectiveDate(LocalDate effectiveDate);
    List<MortgageCase> findByProductCode(String productCode);
    List<MortgageCase> findByExpiryDate(LocalDate expiryDate);
    List<MortgageCase> findByChannel(String channel);
    List<MortgageCase> findByReference(String reference);
}
