package com.ovenstead.cards.ops.repository;

import com.ovenstead.cards.ops.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByAccountId(String accountId);
    List<CardAccount> findByStatus(String status);
    List<CardAccount> findByRegion(String region);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByNote(String note);
    List<CardAccount> findByProductCode(String productCode);
    List<CardAccount> findByChannel(String channel);
    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByReasonCode(String reasonCode);
    List<CardAccount> findByRiskBand(String riskBand);
    List<CardAccount> findByBranchCode(String branchCode);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByDueDate(LocalDate dueDate);
}
