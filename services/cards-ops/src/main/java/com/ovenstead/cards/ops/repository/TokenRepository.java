package com.ovenstead.cards.ops.repository;

import com.ovenstead.cards.ops.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByCurrency(String currency);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByApprovedBy(String approvedBy);
    List<Token> findByAccountId(String accountId);
    List<Token> findByReference(String reference);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByChannel(String channel);
    List<Token> findByProductCode(String productCode);
    List<Token> findByRegion(String region);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByStatus(String status);
    List<Token> findByExternalId(String externalId);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByNote(String note);
}
