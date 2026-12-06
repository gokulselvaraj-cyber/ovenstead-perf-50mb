package com.ovenstead.cards.ops2.repository;

import com.ovenstead.cards.ops2.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByProductCode(String productCode);
    List<CardLimit> findByRiskBand(String riskBand);
    List<CardLimit> findByRegion(String region);
    List<CardLimit> findByDueDate(LocalDate dueDate);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByAccountId(String accountId);
}
