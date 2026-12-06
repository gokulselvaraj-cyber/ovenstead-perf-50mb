package com.ovenstead.fx.worker.repository;

import com.ovenstead.fx.worker.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByRegion(String region);
    List<Netting> findByStatus(String status);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByEffectiveDate(LocalDate effectiveDate);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByReference(String reference);
    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
    List<Netting> findByExternalId(String externalId);
    List<Netting> findByNote(String note);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByReasonCode(String reasonCode);
    List<Netting> findByChannel(String channel);
}
