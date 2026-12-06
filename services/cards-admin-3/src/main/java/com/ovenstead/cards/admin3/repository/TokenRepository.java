package com.ovenstead.cards.admin3.repository;

import com.ovenstead.cards.admin3.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByAccountId(String accountId);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByApprovedBy(String approvedBy);
    List<Token> findByCurrency(String currency);
    List<Token> findByNote(String note);
    List<Token> findByExternalId(String externalId);
    List<Token> findByChannel(String channel);
    List<Token> findByRegion(String region);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByProductCode(String productCode);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByReference(String reference);
    List<Token> findByStatus(String status);
}
