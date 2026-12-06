package com.ovenstead.branch.core3.repository;

import com.ovenstead.branch.core3.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByReasonCode(String reasonCode);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByExternalId(String externalId);
    List<Appointment> findByNote(String note);
    List<Appointment> findByDueDate(LocalDate dueDate);
    List<Appointment> findByRegion(String region);
    List<Appointment> findByProductCode(String productCode);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByExpiryDate(LocalDate expiryDate);
    List<Appointment> findByBranchCode(String branchCode);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByStatus(String status);
    List<Appointment> findByApprovedBy(String approvedBy);
}
