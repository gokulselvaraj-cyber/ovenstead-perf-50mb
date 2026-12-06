package com.ovenstead.onboarding.worker2.repository;

import com.ovenstead.onboarding.worker2.domain.AddressProof;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AddressProofRepository {

    Optional<AddressProof> findById(String id);

    AddressProof save(AddressProof value);

    List<AddressProof> findByProductCode(String productCode);
    List<AddressProof> findByStatus(String status);
    List<AddressProof> findByRegion(String region);
    List<AddressProof> findByCustomerId(String customerId);
    List<AddressProof> findByRiskBand(String riskBand);
    List<AddressProof> findByBranchCode(String branchCode);
    List<AddressProof> findByReasonCode(String reasonCode);
    List<AddressProof> findByEffectiveDate(LocalDate effectiveDate);
    List<AddressProof> findByCurrency(String currency);
    List<AddressProof> findByNote(String note);
    List<AddressProof> findByChannel(String channel);
    List<AddressProof> findByDueDate(LocalDate dueDate);
    List<AddressProof> findByApprovedBy(String approvedBy);
    List<AddressProof> findByExpiryDate(LocalDate expiryDate);
    List<AddressProof> findByAccountId(String accountId);
    List<AddressProof> findByReference(String reference);
    List<AddressProof> findByExternalId(String externalId);
}
