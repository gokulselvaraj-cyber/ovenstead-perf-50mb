package com.ovenstead.fx.rules4.repository;

import com.ovenstead.fx.rules4.domain.Netting;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface NettingRepository {

    Optional<Netting> findById(String id);

    Netting save(Netting value);

    List<Netting> findByStatus(String status);
    List<Netting> findByBranchCode(String branchCode);
    List<Netting> findByEffectiveDate(LocalDate effectiveDate);
    List<Netting> findByReference(String reference);
    List<Netting> findByRegion(String region);
    List<Netting> findByApprovedBy(String approvedBy);
    List<Netting> findByDueDate(LocalDate dueDate);
    List<Netting> findByProductCode(String productCode);
    List<Netting> findByRiskBand(String riskBand);
    List<Netting> findByChannel(String channel);
    List<Netting> findByAccountId(String accountId);
    List<Netting> findByNote(String note);
    List<Netting> findByExpiryDate(LocalDate expiryDate);
    List<Netting> findByCustomerId(String customerId);
    List<Netting> findByReasonCode(String reasonCode);
    List<Netting> findByCurrency(String currency);
    List<Netting> findByExternalId(String externalId);
}
