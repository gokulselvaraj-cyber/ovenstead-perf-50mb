package com.ovenstead.reporting.batch.repository;

import com.ovenstead.reporting.batch.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByProductCode(String productCode);
    List<Schedule> findByRiskBand(String riskBand);
    List<Schedule> findByNote(String note);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByApprovedBy(String approvedBy);
    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByRegion(String region);
    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByAccountId(String accountId);
    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByDueDate(LocalDate dueDate);
    List<Schedule> findByChannel(String channel);
    List<Schedule> findByCustomerId(String customerId);
    List<Schedule> findByCurrency(String currency);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByReference(String reference);
}
