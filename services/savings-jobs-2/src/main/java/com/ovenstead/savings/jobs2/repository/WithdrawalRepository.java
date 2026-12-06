package com.ovenstead.savings.jobs2.repository;

import com.ovenstead.savings.jobs2.domain.Withdrawal;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WithdrawalRepository {

    Optional<Withdrawal> findById(String id);

    Withdrawal save(Withdrawal value);

    List<Withdrawal> findByReference(String reference);
    List<Withdrawal> findByExternalId(String externalId);
    List<Withdrawal> findByCurrency(String currency);
    List<Withdrawal> findByProductCode(String productCode);
    List<Withdrawal> findByNote(String note);
    List<Withdrawal> findByRegion(String region);
    List<Withdrawal> findByStatus(String status);
    List<Withdrawal> findByExpiryDate(LocalDate expiryDate);
    List<Withdrawal> findByAccountId(String accountId);
    List<Withdrawal> findByReasonCode(String reasonCode);
    List<Withdrawal> findByBranchCode(String branchCode);
    List<Withdrawal> findByEffectiveDate(LocalDate effectiveDate);
    List<Withdrawal> findByChannel(String channel);
    List<Withdrawal> findByApprovedBy(String approvedBy);
    List<Withdrawal> findByCustomerId(String customerId);
    List<Withdrawal> findByDueDate(LocalDate dueDate);
    List<Withdrawal> findByRiskBand(String riskBand);
}
