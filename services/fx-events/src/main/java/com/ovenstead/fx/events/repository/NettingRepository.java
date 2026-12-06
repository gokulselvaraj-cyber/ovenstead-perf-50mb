package com.ovenstead.fx.events.repository;

import com.ovenstead.fx.events.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByEffectiveDate(LocalDate effectiveDate);
    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByStatus(String status);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByReasonCode(String reasonCode);
    List<Netting> findByExternalId(String externalId);
    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByRegion(String region);
    List<Netting> findByChannel(String channel);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByNote(String note);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
    List<Netting> findByReference(String reference);
}
