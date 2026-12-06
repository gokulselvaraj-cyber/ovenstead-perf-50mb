package com.ovenstead.reporting.api2.repository;

import com.ovenstead.reporting.api2.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByAccountId(String accountId);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByRegion(String region);
    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByApprovedBy(String approvedBy);
    List<Schedule> findByDueDate(LocalDate dueDate);
    List<Schedule> findByCustomerId(String customerId);
    List<Schedule> findByReference(String reference);
    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByRiskBand(String riskBand);
    List<Schedule> findByChannel(String channel);
    List<Schedule> findByProductCode(String productCode);
    List<Schedule> findByNote(String note);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByCurrency(String currency);
}
