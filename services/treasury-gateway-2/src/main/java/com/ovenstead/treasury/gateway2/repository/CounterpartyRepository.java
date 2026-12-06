package com.ovenstead.treasury.gateway2.repository;

import com.ovenstead.treasury.gateway2.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByProductCode(String productCode);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByRegion(String region);
}
