package com.ovenstead.savings.adapter2.repository;

import com.ovenstead.savings.adapter2.domain.Deposit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface DepositRepository {

    Optional<Deposit> findById(String id);

    Deposit save(Deposit value);

    List<Deposit> findByExternalId(String externalId);
    List<Deposit> findByEffectiveDate(LocalDate effectiveDate);
    List<Deposit> findByExpiryDate(LocalDate expiryDate);
    List<Deposit> findByCustomerId(String customerId);
    List<Deposit> findByDueDate(LocalDate dueDate);
    List<Deposit> findByRegion(String region);
    List<Deposit> findByReference(String reference);
    List<Deposit> findByAccountId(String accountId);
    List<Deposit> findByRiskBand(String riskBand);
    List<Deposit> findByReasonCode(String reasonCode);
    List<Deposit> findByNote(String note);
    List<Deposit> findByProductCode(String productCode);
    List<Deposit> findByStatus(String status);
    List<Deposit> findByCurrency(String currency);
    List<Deposit> findByBranchCode(String branchCode);
    List<Deposit> findByApprovedBy(String approvedBy);
    List<Deposit> findByChannel(String channel);
}
