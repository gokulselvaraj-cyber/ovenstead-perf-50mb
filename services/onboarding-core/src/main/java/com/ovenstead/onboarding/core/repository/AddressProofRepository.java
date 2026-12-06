package com.ovenstead.onboarding.core.repository;

import com.ovenstead.onboarding.core.domain.AddressProof;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AddressProofRepository {

    Optional<AddressProof> findById(String id);

    AddressProof save(AddressProof value);

    List<AddressProof> findByCurrency(String currency);
    List<AddressProof> findByBranchCode(String branchCode);
    List<AddressProof> findByChannel(String channel);
    List<AddressProof> findByExternalId(String externalId);
    List<AddressProof> findByAccountId(String accountId);
    List<AddressProof> findByEffectiveDate(LocalDate effectiveDate);
    List<AddressProof> findByDueDate(LocalDate dueDate);
    List<AddressProof> findByExpiryDate(LocalDate expiryDate);
    List<AddressProof> findByNote(String note);
    List<AddressProof> findByRegion(String region);
    List<AddressProof> findByApprovedBy(String approvedBy);
    List<AddressProof> findByCustomerId(String customerId);
    List<AddressProof> findByReasonCode(String reasonCode);
    List<AddressProof> findByStatus(String status);
    List<AddressProof> findByProductCode(String productCode);
    List<AddressProof> findByReference(String reference);
    List<AddressProof> findByRiskBand(String riskBand);
}
