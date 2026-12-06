package com.ovenstead.branch.rules2.repository;

import com.ovenstead.branch.rules2.domain.Branch;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BranchRepository {

    Optional<Branch> findById(String id);

    Branch save(Branch value);

    List<Branch> findByExternalId(String externalId);
    List<Branch> findByStatus(String status);
    List<Branch> findByCustomerId(String customerId);
    List<Branch> findByDueDate(LocalDate dueDate);
    List<Branch> findByChannel(String channel);
    List<Branch> findByProductCode(String productCode);
    List<Branch> findByEffectiveDate(LocalDate effectiveDate);
    List<Branch> findByExpiryDate(LocalDate expiryDate);
    List<Branch> findByCurrency(String currency);
    List<Branch> findByReference(String reference);
    List<Branch> findByRiskBand(String riskBand);
    List<Branch> findByAccountId(String accountId);
    List<Branch> findByRegion(String region);
    List<Branch> findByReasonCode(String reasonCode);
    List<Branch> findByBranchCode(String branchCode);
    List<Branch> findByNote(String note);
    List<Branch> findByApprovedBy(String approvedBy);
}
