package com.ovenstead.fx.sync.repository;

import com.ovenstead.fx.sync.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByEffectiveDate(LocalDate effectiveDate);
    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByNote(String note);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByReference(String reference);
    List<Netting> findByReasonCode(String reasonCode);
    List<Netting> findByRegion(String region);
    List<Netting> findByChannel(String channel);
    List<Netting> findByExternalId(String externalId);
    List<Netting> findByStatus(String status);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
}
