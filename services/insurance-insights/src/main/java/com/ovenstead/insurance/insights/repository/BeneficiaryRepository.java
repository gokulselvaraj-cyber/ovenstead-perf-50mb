package com.ovenstead.insurance.insights.repository;

import com.ovenstead.insurance.insights.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
}
