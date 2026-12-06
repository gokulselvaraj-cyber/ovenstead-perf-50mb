package com.ovenstead.onboarding.store.repository;

import com.ovenstead.onboarding.store.domain.AddressProof;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AddressProofRepository {

    Optional<AddressProof> findById(String id);

    AddressProof save(AddressProof value);

    List<AddressProof> findByCurrency(String currency);
    List<AddressProof> findByApprovedBy(String approvedBy);
    List<AddressProof> findByReference(String reference);
    List<AddressProof> findByDueDate(LocalDate dueDate);
    List<AddressProof> findByExpiryDate(LocalDate expiryDate);
    List<AddressProof> findByRegion(String region);
    List<AddressProof> findByChannel(String channel);
    List<AddressProof> findByStatus(String status);
    List<AddressProof> findByReasonCode(String reasonCode);
    List<AddressProof> findByAccountId(String accountId);
    List<AddressProof> findByCustomerId(String customerId);
    List<AddressProof> findByEffectiveDate(LocalDate effectiveDate);
    List<AddressProof> findByExternalId(String externalId);
    List<AddressProof> findByNote(String note);
    List<AddressProof> findByBranchCode(String branchCode);
    List<AddressProof> findByRiskBand(String riskBand);
    List<AddressProof> findByProductCode(String productCode);
}
