package com.ovenstead.cards.adapter2.repository;

import com.ovenstead.cards.adapter2.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByChannel(String channel);
    List<CardAccount> findByReasonCode(String reasonCode);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByStatus(String status);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByRegion(String region);
    List<CardAccount> findByDueDate(LocalDate dueDate);
    List<CardAccount> findByAccountId(String accountId);
    List<CardAccount> findByRiskBand(String riskBand);
    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByBranchCode(String branchCode);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<CardAccount> findByNote(String note);
    List<CardAccount> findByProductCode(String productCode);
}
