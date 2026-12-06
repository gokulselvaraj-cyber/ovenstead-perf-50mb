package com.ovenstead.branch.api.repository;

import com.ovenstead.branch.api.domain.Branch;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BranchRepository {

    Optional<Branch> findById(String id);

    Branch save(Branch value);

    List<Branch> findByNote(String note);
    List<Branch> findByStatus(String status);
    List<Branch> findByReference(String reference);
    List<Branch> findByEffectiveDate(LocalDate effectiveDate);
    List<Branch> findByExpiryDate(LocalDate expiryDate);
    List<Branch> findByExternalId(String externalId);
    List<Branch> findByBranchCode(String branchCode);
    List<Branch> findByDueDate(LocalDate dueDate);
    List<Branch> findByChannel(String channel);
    List<Branch> findByCurrency(String currency);
    List<Branch> findByCustomerId(String customerId);
    List<Branch> findByRegion(String region);
    List<Branch> findByAccountId(String accountId);
    List<Branch> findByRiskBand(String riskBand);
    List<Branch> findByReasonCode(String reasonCode);
    List<Branch> findByApprovedBy(String approvedBy);
    List<Branch> findByProductCode(String productCode);
}
