package com.ovenstead.savings.jobs2.repository;

import com.ovenstead.savings.jobs2.domain.Maturity;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface MaturityRepository {

    Optional<Maturity> findById(String id);

    Maturity save(Maturity value);

    List<Maturity> findByAccountId(String accountId);
    List<Maturity> findByCurrency(String currency);
    List<Maturity> findByApprovedBy(String approvedBy);
    List<Maturity> findByProductCode(String productCode);
    List<Maturity> findByExternalId(String externalId);
    List<Maturity> findByBranchCode(String branchCode);
    List<Maturity> findByCustomerId(String customerId);
    List<Maturity> findByEffectiveDate(LocalDate effectiveDate);
    List<Maturity> findByRiskBand(String riskBand);
    List<Maturity> findByReasonCode(String reasonCode);
    List<Maturity> findByRegion(String region);
    List<Maturity> findByStatus(String status);
    List<Maturity> findByNote(String note);
    List<Maturity> findByExpiryDate(LocalDate expiryDate);
    List<Maturity> findByReference(String reference);
    List<Maturity> findByChannel(String channel);
    List<Maturity> findByDueDate(LocalDate dueDate);
}
