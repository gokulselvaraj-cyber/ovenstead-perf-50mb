package com.ovenstead.reporting.sync.repository;

import com.ovenstead.reporting.sync.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByReference(String reference);
    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByRegion(String region);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByAccountId(String accountId);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByDueDate(LocalDate dueDate);
    List<Schedule> findByCurrency(String currency);
    List<Schedule> findByChannel(String channel);
    List<Schedule> findByProductCode(String productCode);
    List<Schedule> findByRiskBand(String riskBand);
    List<Schedule> findByNote(String note);
    List<Schedule> findByCustomerId(String customerId);
    List<Schedule> findByApprovedBy(String approvedBy);
}
