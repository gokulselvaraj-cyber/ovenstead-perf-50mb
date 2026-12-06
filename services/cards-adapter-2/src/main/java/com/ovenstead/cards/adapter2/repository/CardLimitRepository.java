package com.ovenstead.cards.adapter2.repository;

import com.ovenstead.cards.adapter2.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByProductCode(String productCode);
    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByRiskBand(String riskBand);
    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByRegion(String region);
    List<CardLimit> findByAccountId(String accountId);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByDueDate(LocalDate dueDate);
}
