package com.ovenstead.onboarding.events4.repository;

import com.ovenstead.onboarding.events4.domain.AddressProof;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AddressProofRepository {

    Optional<AddressProof> findById(String id);

    AddressProof save(AddressProof value);

    List<AddressProof> findByRiskBand(String riskBand);
    List<AddressProof> findByProductCode(String productCode);
    List<AddressProof> findByDueDate(LocalDate dueDate);
    List<AddressProof> findByRegion(String region);
    List<AddressProof> findByBranchCode(String branchCode);
    List<AddressProof> findByCurrency(String currency);
    List<AddressProof> findByStatus(String status);
    List<AddressProof> findByAccountId(String accountId);
    List<AddressProof> findByCustomerId(String customerId);
    List<AddressProof> findByExternalId(String externalId);
    List<AddressProof> findByReasonCode(String reasonCode);
    List<AddressProof> findByNote(String note);
    List<AddressProof> findByReference(String reference);
    List<AddressProof> findByEffectiveDate(LocalDate effectiveDate);
    List<AddressProof> findByExpiryDate(LocalDate expiryDate);
    List<AddressProof> findByApprovedBy(String approvedBy);
    List<AddressProof> findByChannel(String channel);
}
