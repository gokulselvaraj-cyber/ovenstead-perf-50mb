package com.ovenstead.treasury.gateway3.repository;

import com.ovenstead.treasury.gateway3.domain.Counterparty;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface CounterpartyRepository {

    Optional<Counterparty> findById(String id);

    Counterparty save(Counterparty value);

    List<Counterparty> findByCurrency(String currency);
    List<Counterparty> findByProductCode(String productCode);
    List<Counterparty> findByStatus(String status);
    List<Counterparty> findByExpiryDate(LocalDate expiryDate);
    List<Counterparty> findByExternalId(String externalId);
    List<Counterparty> findByDueDate(LocalDate dueDate);
    List<Counterparty> findByBranchCode(String branchCode);
    List<Counterparty> findByCustomerId(String customerId);
    List<Counterparty> findByEffectiveDate(LocalDate effectiveDate);
    List<Counterparty> findByNote(String note);
    List<Counterparty> findByRegion(String region);
    List<Counterparty> findByReference(String reference);
    List<Counterparty> findByRiskBand(String riskBand);
    List<Counterparty> findByAccountId(String accountId);
    List<Counterparty> findByReasonCode(String reasonCode);
    List<Counterparty> findByApprovedBy(String approvedBy);
    List<Counterparty> findByChannel(String channel);
}
