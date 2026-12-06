package com.ovenstead.insurance.gateway.repository;

import com.ovenstead.insurance.gateway.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByStatus(String status);
}
