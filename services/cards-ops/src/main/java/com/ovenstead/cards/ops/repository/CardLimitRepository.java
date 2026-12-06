package com.ovenstead.cards.ops.repository;

import com.ovenstead.cards.ops.domain.CardLimit;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CardLimitRepository {

    Optional<CardLimit> findById(String id);

    CardLimit save(CardLimit value);

    List<CardLimit> findByProductCode(String productCode);
    List<CardLimit> findByCurrency(String currency);
    List<CardLimit> findByReference(String reference);
    List<CardLimit> findByRegion(String region);
    List<CardLimit> findByChannel(String channel);
    List<CardLimit> findByAccountId(String accountId);
    List<CardLimit> findByApprovedBy(String approvedBy);
    List<CardLimit> findByNote(String note);
    List<CardLimit> findByReasonCode(String reasonCode);
    List<CardLimit> findByBranchCode(String branchCode);
    List<CardLimit> findByCustomerId(String customerId);
    List<CardLimit> findByEffectiveDate(LocalDate effectiveDate);
    List<CardLimit> findByRiskBand(String riskBand);
    List<CardLimit> findByExternalId(String externalId);
    List<CardLimit> findByExpiryDate(LocalDate expiryDate);
    List<CardLimit> findByDueDate(LocalDate dueDate);
    List<CardLimit> findByStatus(String status);
}
