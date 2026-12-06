package com.ovenstead.branch.api.repository;

import com.ovenstead.branch.api.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByReasonCode(String reasonCode);
    List<Appointment> findByRegion(String region);
    List<Appointment> findByApprovedBy(String approvedBy);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByBranchCode(String branchCode);
    List<Appointment> findByExpiryDate(LocalDate expiryDate);
    List<Appointment> findByProductCode(String productCode);
    List<Appointment> findByNote(String note);
    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByExternalId(String externalId);
    List<Appointment> findByDueDate(LocalDate dueDate);
}
