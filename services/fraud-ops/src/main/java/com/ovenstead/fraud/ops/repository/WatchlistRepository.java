package com.ovenstead.fraud.ops.repository;

import com.ovenstead.fraud.ops.domain.Watchlist;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WatchlistRepository {

    Optional<Watchlist> findById(String id);

    Watchlist save(Watchlist value);

    List<Watchlist> findByAccountId(String accountId);
    List<Watchlist> findByReasonCode(String reasonCode);
    List<Watchlist> findByStatus(String status);
    List<Watchlist> findByCustomerId(String customerId);
    List<Watchlist> findByRegion(String region);
    List<Watchlist> findByReference(String reference);
    List<Watchlist> findByEffectiveDate(LocalDate effectiveDate);
    List<Watchlist> findByProductCode(String productCode);
    List<Watchlist> findByExternalId(String externalId);
    List<Watchlist> findByChannel(String channel);
    List<Watchlist> findByBranchCode(String branchCode);
    List<Watchlist> findByCurrency(String currency);
    List<Watchlist> findByRiskBand(String riskBand);
    List<Watchlist> findByApprovedBy(String approvedBy);
    List<Watchlist> findByDueDate(LocalDate dueDate);
    List<Watchlist> findByExpiryDate(LocalDate expiryDate);
    List<Watchlist> findByNote(String note);
}
