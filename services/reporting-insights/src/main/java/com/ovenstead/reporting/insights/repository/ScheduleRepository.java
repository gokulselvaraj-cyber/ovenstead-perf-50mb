package com.ovenstead.reporting.insights.repository;

import com.ovenstead.reporting.insights.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByCurrency(String currency);
    List<Schedule> findByDueDate(LocalDate dueDate);
    List<Schedule> findByChannel(String channel);
    List<Schedule> findByRiskBand(String riskBand);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByRegion(String region);
    List<Schedule> findByProductCode(String productCode);
    List<Schedule> findByReference(String reference);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByAccountId(String accountId);
    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByApprovedBy(String approvedBy);
    List<Schedule> findByNote(String note);
    List<Schedule> findByCustomerId(String customerId);
}
