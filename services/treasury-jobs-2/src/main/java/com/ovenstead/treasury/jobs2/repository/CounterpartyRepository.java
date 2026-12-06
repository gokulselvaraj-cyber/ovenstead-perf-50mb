package com.ovenstead.treasury.jobs2.repository;

import com.ovenstead.treasury.jobs2.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByProductCode(String productCode);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByCurrency(String currency);
}
