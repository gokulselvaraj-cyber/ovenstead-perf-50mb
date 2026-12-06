package com.ovenstead.branch.core.repository;

import com.ovenstead.branch.core.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByRegion(String region);
    List<CashDrawer> findByStatus(String status);
    List<CashDrawer> findByRiskBand(String riskBand);
    List<CashDrawer> findByExternalId(String externalId);
    List<CashDrawer> findByNote(String note);
    List<CashDrawer> findByDueDate(LocalDate dueDate);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
    List<CashDrawer> findByReference(String reference);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByCurrency(String currency);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByApprovedBy(String approvedBy);
    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByAccountId(String accountId);
    List<CashDrawer> findByChannel(String channel);
    List<CashDrawer> findByCustomerId(String customerId);
    List<CashDrawer> findByReasonCode(String reasonCode);
}
