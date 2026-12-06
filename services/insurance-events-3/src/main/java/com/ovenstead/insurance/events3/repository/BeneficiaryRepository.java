package com.ovenstead.insurance.events3.repository;

import com.ovenstead.insurance.events3.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByBranchCode(String branchCode);
}
