package com.ovenstead.cards.adapter2.repository;

import com.ovenstead.cards.adapter2.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByAccountId(String accountId);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByNote(String note);
    List<Token> findByStatus(String status);
    List<Token> findByCurrency(String currency);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByChannel(String channel);
    List<Token> findByExternalId(String externalId);
    List<Token> findByReference(String reference);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByRegion(String region);
    List<Token> findByProductCode(String productCode);
    List<Token> findByApprovedBy(String approvedBy);
}
