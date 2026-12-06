package com.ovenstead.insurance.store.repository;

import com.ovenstead.insurance.store.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByReference(String reference);
}
