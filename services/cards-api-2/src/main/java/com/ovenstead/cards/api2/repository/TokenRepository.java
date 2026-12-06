package com.ovenstead.cards.api2.repository;

import com.ovenstead.cards.api2.domain.Token;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface TokenRepository {

    Optional<Token> findById(String id);

    Token save(Token value);

    List<Token> findByCurrency(String currency);
    List<Token> findByRiskBand(String riskBand);
    List<Token> findByRegion(String region);
    List<Token> findByCustomerId(String customerId);
    List<Token> findByExternalId(String externalId);
    List<Token> findByStatus(String status);
    List<Token> findByApprovedBy(String approvedBy);
    List<Token> findByDueDate(LocalDate dueDate);
    List<Token> findByProductCode(String productCode);
    List<Token> findByExpiryDate(LocalDate expiryDate);
    List<Token> findByAccountId(String accountId);
    List<Token> findByReasonCode(String reasonCode);
    List<Token> findByChannel(String channel);
    List<Token> findByBranchCode(String branchCode);
    List<Token> findByEffectiveDate(LocalDate effectiveDate);
    List<Token> findByReference(String reference);
    List<Token> findByNote(String note);
}
