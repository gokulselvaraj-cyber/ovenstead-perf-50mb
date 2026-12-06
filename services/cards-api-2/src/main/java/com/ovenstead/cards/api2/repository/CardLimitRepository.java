package com.ovenstead.cards.api2.repository;

import com.ovenstead.cards.api2.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByStatus(String status);
    List<CardLimit> findByRiskBand(String riskBand);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByRegion(String region);
    List<CardLimit> findByProductCode(String productCode);
    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByAccountId(String accountId);
    List<CardLimit> findByDueDate(LocalDate dueDate);
    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByReference(String reference);
}
