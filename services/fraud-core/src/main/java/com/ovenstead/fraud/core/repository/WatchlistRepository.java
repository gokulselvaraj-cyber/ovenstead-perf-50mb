package com.ovenstead.fraud.core.repository;

import com.ovenstead.fraud.core.domain.Watchlist;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WatchlistRepository {

    Optional<Watchlist> findById(String id);

    Watchlist save(Watchlist value);

    List<Watchlist> findByRiskBand(String riskBand);
    List<Watchlist> findByReference(String reference);
    List<Watchlist> findByApprovedBy(String approvedBy);
    List<Watchlist> findByCurrency(String currency);
    List<Watchlist> findByExpiryDate(LocalDate expiryDate);
    List<Watchlist> findByChannel(String channel);
    List<Watchlist> findByCustomerId(String customerId);
    List<Watchlist> findByAccountId(String accountId);
    List<Watchlist> findByExternalId(String externalId);
    List<Watchlist> findByBranchCode(String branchCode);
    List<Watchlist> findByStatus(String status);
    List<Watchlist> findByNote(String note);
    List<Watchlist> findByDueDate(LocalDate dueDate);
    List<Watchlist> findByRegion(String region);
    List<Watchlist> findByEffectiveDate(LocalDate effectiveDate);
    List<Watchlist> findByReasonCode(String reasonCode);
    List<Watchlist> findByProductCode(String productCode);
}
