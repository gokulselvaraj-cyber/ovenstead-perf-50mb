package com.ovenstead.branch.batch2.repository;

import com.ovenstead.branch.batch2.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByCustomerId(String customerId);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByRegion(String region);
    List<CashDrawer> findByRiskBand(String riskBand);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByReference(String reference);
    List<CashDrawer> findByAccountId(String accountId);
    List<CashDrawer> findByReasonCode(String reasonCode);
    List<CashDrawer> findByExternalId(String externalId);
    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByCurrency(String currency);
    List<CashDrawer> findByDueDate(LocalDate dueDate);
    List<CashDrawer> findByStatus(String status);
    List<CashDrawer> findByChannel(String channel);
    List<CashDrawer> findByApprovedBy(String approvedBy);
    List<CashDrawer> findByNote(String note);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
}
