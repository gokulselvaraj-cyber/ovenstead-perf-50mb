package com.ovenstead.cards.events.repository;

import com.ovenstead.cards.events.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByAccountId(String accountId);
    List<Token> findByStatus(String status);
    List<Token> findByCurrency(String currency);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByRegion(String region);
    List<Token> findByChannel(String channel);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByProductCode(String productCode);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByNote(String note);
    List<Token> findByApprovedBy(String approvedBy);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByReference(String reference);
    List<Token> findByExternalId(String externalId);
}
