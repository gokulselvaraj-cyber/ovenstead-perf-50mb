package com.ovenstead.cards.admin3.repository;

import com.ovenstead.cards.admin3.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByStatus(String status);
    List<CardAccount> findByRegion(String region);
    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByBranchCode(String branchCode);
    List<CardAccount> findByRiskBand(String riskBand);
    List<CardAccount> findByChannel(String channel);
    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByDueDate(LocalDate dueDate);
    List<CardAccount> findByReasonCode(String reasonCode);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByNote(String note);
    List<CardAccount> findByProductCode(String productCode);
    List<CardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<CardAccount> findByAccountId(String accountId);
}
