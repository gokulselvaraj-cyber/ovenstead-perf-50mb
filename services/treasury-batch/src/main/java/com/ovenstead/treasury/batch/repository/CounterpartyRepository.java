package com.ovenstead.treasury.batch.repository;

import com.ovenstead.treasury.batch.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByProductCode(String productCode);
}
