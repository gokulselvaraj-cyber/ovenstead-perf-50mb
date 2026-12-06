package com.ovenstead.fx.adapter.repository;

import com.ovenstead.fx.adapter.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
    List<Netting> findByEffectiveDate(LocalDate effectiveDate);
    List<Netting> findByExternalId(String externalId);
    List<Netting> findByReference(String reference);
    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByNote(String note);
    List<Netting> findByRegion(String region);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByStatus(String status);
    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByChannel(String channel);
    List<Netting> findByReasonCode(String reasonCode);
}
