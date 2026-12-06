package com.ovenstead.savings.insights.repository;

import com.ovenstead.savings.insights.domain.Deposit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DepositRepository {

    Optional<Deposit> findById(String id);

    Deposit save(Deposit value);

    List<Deposit> findByReference(String reference);
    List<Deposit> findByExternalId(String externalId);
    List<Deposit> findByNote(String note);
    List<Deposit> findByAccountId(String accountId);
    List<Deposit> findByRiskBand(String riskBand);
    List<Deposit> findByApprovedBy(String approvedBy);
    List<Deposit> findByProductCode(String productCode);
    List<Deposit> findByExpiryDate(LocalDate expiryDate);
    List<Deposit> findByCurrency(String currency);
    List<Deposit> findByCustomerId(String customerId);
    List<Deposit> findByReasonCode(String reasonCode);
    List<Deposit> findByEffectiveDate(LocalDate effectiveDate);
    List<Deposit> findByBranchCode(String branchCode);
    List<Deposit> findByChannel(String channel);
    List<Deposit> findByDueDate(LocalDate dueDate);
    List<Deposit> findByRegion(String region);
    List<Deposit> findByStatus(String status);
}
