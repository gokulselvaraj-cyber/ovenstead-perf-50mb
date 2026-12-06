package com.ovenstead.cards.api4.repository;

import com.ovenstead.cards.api4.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByReasonCode(String reasonCode);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByRegion(String region);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByRiskBand(String riskBand);
    List<CardAccount> findByStatus(String status);
    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByDueDate(LocalDate dueDate);
    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByNote(String note);
    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByProductCode(String productCode);
    List<CardAccount> findByAccountId(String accountId);
    List<CardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<CardAccount> findByChannel(String channel);
    List<CardAccount> findByBranchCode(String branchCode);
}
