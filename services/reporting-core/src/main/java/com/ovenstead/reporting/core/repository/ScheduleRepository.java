package com.ovenstead.reporting.core.repository;

import com.ovenstead.reporting.core.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByCurrency(String currency);
    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByAccountId(String accountId);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByProductCode(String productCode);
    List<Schedule> findByDueDate(LocalDate dueDate);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByRegion(String region);
    List<Schedule> findByReference(String reference);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByApprovedBy(String approvedBy);
    List<Schedule> findByRiskBand(String riskBand);
    List<Schedule> findByCustomerId(String customerId);
    List<Schedule> findByNote(String note);
    List<Schedule> findByChannel(String channel);
}
