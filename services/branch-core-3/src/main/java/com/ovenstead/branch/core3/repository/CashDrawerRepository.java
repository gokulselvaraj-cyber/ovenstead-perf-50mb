package com.ovenstead.branch.core3.repository;

import com.ovenstead.branch.core3.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByStatus(String status);
    List<CashDrawer> findByDueDate(LocalDate dueDate);
    List<CashDrawer> findByCurrency(String currency);
    List<CashDrawer> findByCustomerId(String customerId);
    List<CashDrawer> findByReference(String reference);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByApprovedBy(String approvedBy);
    List<CashDrawer> findByAccountId(String accountId);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
    List<CashDrawer> findByChannel(String channel);
    List<CashDrawer> findByRiskBand(String riskBand);
    List<CashDrawer> findByReasonCode(String reasonCode);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByRegion(String region);
    List<CashDrawer> findByNote(String note);
    List<CashDrawer> findByExternalId(String externalId);
}
