package com.ovenstead.treasury.events.repository;

import com.ovenstead.treasury.events.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByProductCode(String productCode);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByExternalId(String externalId);
}
