package com.ovenstead.insurance.worker2.repository;

import com.ovenstead.insurance.worker2.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByStatus(String status);
}
