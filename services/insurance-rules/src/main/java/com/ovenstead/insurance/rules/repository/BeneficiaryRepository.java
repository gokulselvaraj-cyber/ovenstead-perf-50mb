package com.ovenstead.insurance.rules.repository;

import com.ovenstead.insurance.rules.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByRiskBand(String riskBand);
}
