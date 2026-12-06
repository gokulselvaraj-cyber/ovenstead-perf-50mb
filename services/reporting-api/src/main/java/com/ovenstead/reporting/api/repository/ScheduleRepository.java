package com.ovenstead.reporting.api.repository;

import com.ovenstead.reporting.api.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByCustomerId(String customerId);
    List<Schedule> findByNote(String note);
    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByApprovedBy(String approvedBy);
    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByRegion(String region);
    List<Schedule> findByRiskBand(String riskBand);
    List<Schedule> findByChannel(String channel);
    List<Schedule> findByReference(String reference);
    List<Schedule> findByAccountId(String accountId);
    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByDueDate(LocalDate dueDate);
    List<Schedule> findByCurrency(String currency);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByProductCode(String productCode);
}
