package com.ovenstead.cards.insights2.repository;

import com.ovenstead.cards.insights2.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByProductCode(String productCode);
    List<CardLimit> findByAccountId(String accountId);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByRegion(String region);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByDueDate(LocalDate dueDate);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByRiskBand(String riskBand);
}
