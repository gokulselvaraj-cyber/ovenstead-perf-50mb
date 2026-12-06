package com.ovenstead.fx.rules3.repository;

import com.ovenstead.fx.rules3.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByEffectiveDate(LocalDate effectiveDate);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByExternalId(String externalId);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByReference(String reference);
    List<Netting> findByChannel(String channel);
    List<Netting> findByRegion(String region);
    List<Netting> findByNote(String note);
    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByStatus(String status);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByReasonCode(String reasonCode);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
}
