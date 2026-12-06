package com.ovenstead.treasury.admin.repository;

import com.ovenstead.treasury.admin.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByProductCode(String productCode);
}
