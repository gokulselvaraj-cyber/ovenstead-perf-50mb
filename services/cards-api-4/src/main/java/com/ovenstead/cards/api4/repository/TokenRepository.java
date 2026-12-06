package com.ovenstead.cards.api4.repository;

import com.ovenstead.cards.api4.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByNote(String note);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByProductCode(String productCode);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByExternalId(String externalId);
    List<Token> findByStatus(String status);
    List<Token> findByChannel(String channel);
    List<Token> findByAccountId(String accountId);
    List<Token> findByCurrency(String currency);
    List<Token> findByReference(String reference);
    List<Token> findByApprovedBy(String approvedBy);
    List<Token> findByRegion(String region);
}
