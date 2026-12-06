package com.ovenstead.reporting.adapter2.repository;

import com.ovenstead.reporting.adapter2.domain.Schedule;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface ScheduleRepository {

    Optional<Schedule> findById(String id);

    Schedule save(Schedule value);

    List<Schedule> findByEffectiveDate(LocalDate effectiveDate);
    List<Schedule> findByExternalId(String externalId);
    List<Schedule> findByBranchCode(String branchCode);
    List<Schedule> findByChannel(String channel);
    List<Schedule> findByCurrency(String currency);
    List<Schedule> findByCustomerId(String customerId);
    List<Schedule> findByProductCode(String productCode);
    List<Schedule> findByRiskBand(String riskBand);
    List<Schedule> findByExpiryDate(LocalDate expiryDate);
    List<Schedule> findByAccountId(String accountId);
    List<Schedule> findByApprovedBy(String approvedBy);
    List<Schedule> findByDueDate(LocalDate dueDate);
    List<Schedule> findByNote(String note);
    List<Schedule> findByReasonCode(String reasonCode);
    List<Schedule> findByStatus(String status);
    List<Schedule> findByRegion(String region);
    List<Schedule> findByReference(String reference);
}
