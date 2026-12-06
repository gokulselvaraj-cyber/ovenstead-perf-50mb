package com.ovenstead.branch.api.repository;

import com.ovenstead.branch.api.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByReference(String reference);
    List<CashDrawer> findByStatus(String status);
    List<CashDrawer> findByChannel(String channel);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByApprovedBy(String approvedBy);
    List<CashDrawer> findByNote(String note);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByCurrency(String currency);
    List<CashDrawer> findByAccountId(String accountId);
    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByRegion(String region);
    List<CashDrawer> findByCustomerId(String customerId);
    List<CashDrawer> findByDueDate(LocalDate dueDate);
    List<CashDrawer> findByReasonCode(String reasonCode);
    List<CashDrawer> findByRiskBand(String riskBand);
    List<CashDrawer> findByExternalId(String externalId);
}
