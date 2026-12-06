package com.ovenstead.cards.jobs.repository;

import com.ovenstead.cards.jobs.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByProductCode(String productCode);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByAccountId(String accountId);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByRegion(String region);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByRiskBand(String riskBand);
    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByDueDate(LocalDate dueDate);
}
