package com.ovenstead.insurance.events2.repository;

import com.ovenstead.insurance.events2.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByRiskBand(String riskBand);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
}
