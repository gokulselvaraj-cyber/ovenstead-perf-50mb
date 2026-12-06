package com.ovenstead.branch.rules2.repository;

import com.ovenstead.branch.rules2.domain.CashDrawer;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CashDrawerRepository {

    Optional<CashDrawer> findById(String id);

    CashDrawer save(CashDrawer value);

    List<CashDrawer> findByBranchCode(String branchCode);
    List<CashDrawer> findByRegion(String region);
    List<CashDrawer> findByExpiryDate(LocalDate expiryDate);
    List<CashDrawer> findByStatus(String status);
    List<CashDrawer> findByReference(String reference);
    List<CashDrawer> findByCurrency(String currency);
    List<CashDrawer> findByExternalId(String externalId);
    List<CashDrawer> findByChannel(String channel);
    List<CashDrawer> findByProductCode(String productCode);
    List<CashDrawer> findByReasonCode(String reasonCode);
    List<CashDrawer> findByEffectiveDate(LocalDate effectiveDate);
    List<CashDrawer> findByRiskBand(String riskBand);
    List<CashDrawer> findByAccountId(String accountId);
    List<CashDrawer> findByCustomerId(String customerId);
    List<CashDrawer> findByNote(String note);
    List<CashDrawer> findByDueDate(LocalDate dueDate);
    List<CashDrawer> findByApprovedBy(String approvedBy);
}
