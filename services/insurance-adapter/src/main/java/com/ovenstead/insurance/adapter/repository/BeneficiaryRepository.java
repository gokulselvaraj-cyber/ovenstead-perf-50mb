package com.ovenstead.insurance.adapter.repository;

import com.ovenstead.insurance.adapter.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByReasonCode(String reasonCode);
}
