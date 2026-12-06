package com.ovenstead.savings.insights.repository;

import com.ovenstead.savings.insights.domain.Withdrawal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WithdrawalRepository {

    Optional<Withdrawal> findById(String id);

    Withdrawal save(Withdrawal value);

    List<Withdrawal> findByNote(String note);
    List<Withdrawal> findByBranchCode(String branchCode);
    List<Withdrawal> findByCustomerId(String customerId);
    List<Withdrawal> findByExpiryDate(LocalDate expiryDate);
    List<Withdrawal> findByStatus(String status);
    List<Withdrawal> findByExternalId(String externalId);
    List<Withdrawal> findByChannel(String channel);
    List<Withdrawal> findByApprovedBy(String approvedBy);
    List<Withdrawal> findByRegion(String region);
    List<Withdrawal> findByEffectiveDate(LocalDate effectiveDate);
    List<Withdrawal> findByRiskBand(String riskBand);
    List<Withdrawal> findByDueDate(LocalDate dueDate);
    List<Withdrawal> findByProductCode(String productCode);
    List<Withdrawal> findByReasonCode(String reasonCode);
    List<Withdrawal> findByAccountId(String accountId);
    List<Withdrawal> findByReference(String reference);
    List<Withdrawal> findByCurrency(String currency);
}
