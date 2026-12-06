package com.ovenstead.cards.ops2.repository;

import com.ovenstead.cards.ops2.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByApprovedBy(String approvedBy);
    List<Token> findByStatus(String status);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByProductCode(String productCode);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByRegion(String region);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByReference(String reference);
    List<Token> findByChannel(String channel);
    List<Token> findByAccountId(String accountId);
    List<Token> findByCurrency(String currency);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByNote(String note);
    List<Token> findByExternalId(String externalId);
    List<Token> findByCustomerId(String customerId);
}
