package com.ovenstead.insurance.ops2.repository;

import com.ovenstead.insurance.ops2.domain.Beneficiary;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BeneficiaryRepository {

    Optional<Beneficiary> findById(String id);

    Beneficiary save(Beneficiary value);

    List<Beneficiary> findByCustomerId(String customerId);
    List<Beneficiary> findByReasonCode(String reasonCode);
    List<Beneficiary> findByNote(String note);
    List<Beneficiary> findByRegion(String region);
    List<Beneficiary> findByDueDate(LocalDate dueDate);
    List<Beneficiary> findByProductCode(String productCode);
    List<Beneficiary> findByApprovedBy(String approvedBy);
    List<Beneficiary> findByCurrency(String currency);
    List<Beneficiary> findByBranchCode(String branchCode);
    List<Beneficiary> findByStatus(String status);
    List<Beneficiary> findByAccountId(String accountId);
    List<Beneficiary> findByReference(String reference);
    List<Beneficiary> findByExternalId(String externalId);
    List<Beneficiary> findByExpiryDate(LocalDate expiryDate);
    List<Beneficiary> findByEffectiveDate(LocalDate effectiveDate);
    List<Beneficiary> findByChannel(String channel);
    List<Beneficiary> findByRiskBand(String riskBand);
}
