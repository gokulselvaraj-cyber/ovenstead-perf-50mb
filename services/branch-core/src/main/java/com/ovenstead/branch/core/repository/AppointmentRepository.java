package com.ovenstead.branch.core.repository;

import com.ovenstead.branch.core.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByStatus(String status);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByDueDate(LocalDate dueDate);
    List<Appointment> findByApprovedBy(String approvedBy);
    List<Appointment> findByReasonCode(String reasonCode);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByExternalId(String externalId);
    List<Appointment> findByExpiryDate(LocalDate expiryDate);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByRegion(String region);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByNote(String note);
    List<Appointment> findByBranchCode(String branchCode);
    List<Appointment> findByProductCode(String productCode);
}
