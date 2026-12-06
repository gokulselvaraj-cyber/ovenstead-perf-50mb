package com.ovenstead.collections.store2.repository;

import com.ovenstead.collections.store2.domain.WriteOff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WriteOffRepository {

    Optional<WriteOff> findById(String id);

    WriteOff save(WriteOff value);

    List<WriteOff> findByDueDate(LocalDate dueDate);
    List<WriteOff> findByBranchCode(String branchCode);
    List<WriteOff> findByApprovedBy(String approvedBy);
    List<WriteOff> findByChannel(String channel);
    List<WriteOff> findByCurrency(String currency);
    List<WriteOff> findByStatus(String status);
    List<WriteOff> findByReference(String reference);
    List<WriteOff> findByAccountId(String accountId);
    List<WriteOff> findByExternalId(String externalId);
    List<WriteOff> findByCustomerId(String customerId);
    List<WriteOff> findByProductCode(String productCode);
    List<WriteOff> findByEffectiveDate(LocalDate effectiveDate);
    List<WriteOff> findByReasonCode(String reasonCode);
    List<WriteOff> findByRiskBand(String riskBand);
    List<WriteOff> findByRegion(String region);
    List<WriteOff> findByExpiryDate(LocalDate expiryDate);
    List<WriteOff> findByNote(String note);
}
