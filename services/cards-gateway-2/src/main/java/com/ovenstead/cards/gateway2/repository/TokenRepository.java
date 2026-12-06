package com.ovenstead.cards.gateway2.repository;

import com.ovenstead.cards.gateway2.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByNote(String note);
    List<Token> findByApprovedBy(String approvedBy);
    List<Token> findByProductCode(String productCode);
    List<Token> findByChannel(String channel);
    List<Token> findByRegion(String region);
    List<Token> findByAccountId(String accountId);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByCurrency(String currency);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByStatus(String status);
    List<Token> findByReference(String reference);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByExternalId(String externalId);
    List<Token> findByExpiryDate(LocalDate expiryDate);
}
