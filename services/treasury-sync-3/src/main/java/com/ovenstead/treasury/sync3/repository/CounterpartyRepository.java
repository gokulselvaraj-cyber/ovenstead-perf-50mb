package com.ovenstead.treasury.sync3.repository;

import com.ovenstead.treasury.sync3.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByProductCode(String productCode);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByExternalId(String externalId);
}
