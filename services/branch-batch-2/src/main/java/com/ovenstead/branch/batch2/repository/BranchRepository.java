package com.ovenstead.branch.batch2.repository;

import com.ovenstead.branch.batch2.domain.Branch;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BranchRepository {

    Optional<Branch> findById(String id);

    Branch save(Branch value);

    List<Branch> findByReasonCode(String reasonCode);
    List<Branch> findByRiskBand(String riskBand);
    List<Branch> findByCustomerId(String customerId);
    List<Branch> findByApprovedBy(String approvedBy);
    List<Branch> findByReference(String reference);
    List<Branch> findByExternalId(String externalId);
    List<Branch> findByProductCode(String productCode);
    List<Branch> findByEffectiveDate(LocalDate effectiveDate);
    List<Branch> findByRegion(String region);
    List<Branch> findByExpiryDate(LocalDate expiryDate);
    List<Branch> findByNote(String note);
    List<Branch> findByDueDate(LocalDate dueDate);
    List<Branch> findByBranchCode(String branchCode);
    List<Branch> findByCurrency(String currency);
    List<Branch> findByAccountId(String accountId);
    List<Branch> findByChannel(String channel);
    List<Branch> findByStatus(String status);
}
