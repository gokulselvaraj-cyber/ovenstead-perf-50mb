package com.ovenstead.treasury.gateway.repository;

import com.ovenstead.treasury.gateway.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByProductCode(String productCode);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByRegion(String region);
}
