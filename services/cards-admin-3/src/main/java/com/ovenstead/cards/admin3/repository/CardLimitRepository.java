package com.ovenstead.cards.admin3.repository;

import com.ovenstead.cards.admin3.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByDueDate(LocalDate dueDate);
    List<CardLimit> findByAccountId(String accountId);
    List<CardLimit> findByRegion(String region);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByProductCode(String productCode);
    List<CardLimit> findByRiskBand(String riskBand);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByApprovedBy(String approvedBy);
}
