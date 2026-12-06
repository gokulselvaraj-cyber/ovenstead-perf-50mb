package com.ovenstead.cards.gateway2.repository;

import com.ovenstead.cards.gateway2.domain.CardAccount;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardAccountRepository {

    Optional<CardAccount> findById(String id);

    CardAccount save(CardAccount value);

    List<CardAccount> findByExternalId(String externalId);
    List<CardAccount> findByBranchCode(String branchCode);
    List<CardAccount> findByExpiryDate(LocalDate expiryDate);
    List<CardAccount> findByReference(String reference);
    List<CardAccount> findByCustomerId(String customerId);
    List<CardAccount> findByDueDate(LocalDate dueDate);
    List<CardAccount> findByProductCode(String productCode);
    List<CardAccount> findByStatus(String status);
    List<CardAccount> findByRegion(String region);
    List<CardAccount> findByEffectiveDate(LocalDate effectiveDate);
    List<CardAccount> findByApprovedBy(String approvedBy);
    List<CardAccount> findByRiskBand(String riskBand);
    List<CardAccount> findByNote(String note);
    List<CardAccount> findByCurrency(String currency);
    List<CardAccount> findByAccountId(String accountId);
    List<CardAccount> findByReasonCode(String reasonCode);
    List<CardAccount> findByChannel(String channel);
}
