package com.ovenstead.treasury.admin4.repository;

import com.ovenstead.treasury.admin4.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByChannel(String channel);
    List<Counterparty> findByProductCode(String productCode);
}
