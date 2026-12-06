package com.ovenstead.insurance.batch.repository;

import com.ovenstead.insurance.batch.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
}
