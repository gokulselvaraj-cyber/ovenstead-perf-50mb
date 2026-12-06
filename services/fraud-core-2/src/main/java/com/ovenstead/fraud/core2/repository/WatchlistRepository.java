package com.ovenstead.fraud.core2.repository;

import com.ovenstead.fraud.core2.domain.Watchlist;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WatchlistRepository {

    Optional<Watchlist> findById(String id);

    Watchlist save(Watchlist value);

    List<Watchlist> findByProductCode(String productCode);
    List<Watchlist> findByChannel(String channel);
    List<Watchlist> findByEffectiveDate(LocalDate effectiveDate);
    List<Watchlist> findByExternalId(String externalId);
    List<Watchlist> findByAccountId(String accountId);
    List<Watchlist> findByNote(String note);
    List<Watchlist> findByCustomerId(String customerId);
    List<Watchlist> findByDueDate(LocalDate dueDate);
    List<Watchlist> findByRegion(String region);
    List<Watchlist> findByReasonCode(String reasonCode);
    List<Watchlist> findByExpiryDate(LocalDate expiryDate);
    List<Watchlist> findByBranchCode(String branchCode);
    List<Watchlist> findByCurrency(String currency);
    List<Watchlist> findByStatus(String status);
    List<Watchlist> findByRiskBand(String riskBand);
    List<Watchlist> findByReference(String reference);
    List<Watchlist> findByApprovedBy(String approvedBy);
}
