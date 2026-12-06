package com.ovenstead.collections.events2.repository;

import com.ovenstead.collections.events2.domain.WriteOff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WriteOffRepository {

    Optional<WriteOff> findById(String id);

    WriteOff save(WriteOff value);

    List<WriteOff> findByExpiryDate(LocalDate expiryDate);
    List<WriteOff> findByRegion(String region);
    List<WriteOff> findByReasonCode(String reasonCode);
    List<WriteOff> findByStatus(String status);
    List<WriteOff> findByCustomerId(String customerId);
    List<WriteOff> findByProductCode(String productCode);
    List<WriteOff> findByExternalId(String externalId);
    List<WriteOff> findByAccountId(String accountId);
    List<WriteOff> findByRiskBand(String riskBand);
    List<WriteOff> findByCurrency(String currency);
    List<WriteOff> findByChannel(String channel);
    List<WriteOff> findByEffectiveDate(LocalDate effectiveDate);
    List<WriteOff> findByReference(String reference);
    List<WriteOff> findByNote(String note);
    List<WriteOff> findByBranchCode(String branchCode);
    List<WriteOff> findByDueDate(LocalDate dueDate);
    List<WriteOff> findByApprovedBy(String approvedBy);
}
