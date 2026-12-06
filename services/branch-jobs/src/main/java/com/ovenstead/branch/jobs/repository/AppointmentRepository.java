package com.ovenstead.branch.jobs.repository;

import com.ovenstead.branch.jobs.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByStatus(String status);
    List<Appointment> findByApprovedBy(String approvedBy);
    List<Appointment> findByNote(String note);
    List<Appointment> findByExternalId(String externalId);
    List<Appointment> findByExpiryDate(LocalDate expiryDate);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByBranchCode(String branchCode);
    List<Appointment> findByRegion(String region);
    List<Appointment> findByReasonCode(String reasonCode);
    List<Appointment> findByProductCode(String productCode);
    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByDueDate(LocalDate dueDate);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByAccountId(String accountId);
}
