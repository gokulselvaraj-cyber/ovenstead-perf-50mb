package com.ovenstead.treasury.events2.repository;

import com.ovenstead.treasury.events2.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByProductCode(String productCode);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByBranchCode(String branchCode);
}
