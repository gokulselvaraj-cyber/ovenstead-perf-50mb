package com.ovenstead.collections.admin.repository;

import com.ovenstead.collections.admin.domain.WriteOff;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface WriteOffRepository {

    Optional<WriteOff> findById(String id);

    WriteOff save(WriteOff value);

    List<WriteOff> findByCurrency(String currency);
    List<WriteOff> findByChannel(String channel);
    List<WriteOff> findByRegion(String region);
    List<WriteOff> findByAccountId(String accountId);
    List<WriteOff> findByReference(String reference);
    List<WriteOff> findByReasonCode(String reasonCode);
    List<WriteOff> findByStatus(String status);
    List<WriteOff> findByExternalId(String externalId);
    List<WriteOff> findByProductCode(String productCode);
    List<WriteOff> findByEffectiveDate(LocalDate effectiveDate);
    List<WriteOff> findByApprovedBy(String approvedBy);
    List<WriteOff> findByExpiryDate(LocalDate expiryDate);
    List<WriteOff> findByDueDate(LocalDate dueDate);
    List<WriteOff> findByRiskBand(String riskBand);
    List<WriteOff> findByNote(String note);
    List<WriteOff> findByBranchCode(String branchCode);
    List<WriteOff> findByCustomerId(String customerId);
}
