package com.ovenstead.cards.ops2.repository;

import com.ovenstead.cards.ops2.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByChannel(String channel);
    List<CardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByNote(String note);
    List<CardAccount> findByBranchCode(String branchCode);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByRiskBand(String riskBand);
    List<CardAccount> findByDueDate(LocalDate dueDate);
    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByRegion(String region);
    List<CardAccount> findByAccountId(String accountId);
    List<CardAccount> findByReasonCode(String reasonCode);
    List<CardAccount> findByProductCode(String productCode);
    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByStatus(String status);
}
