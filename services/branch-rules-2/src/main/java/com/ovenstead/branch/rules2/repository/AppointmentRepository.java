package com.ovenstead.branch.rules2.repository;

import com.ovenstead.branch.rules2.domain.Appointment;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AppointmentRepository {

    Optional<Appointment> findById(String id);

    Appointment save(Appointment value);

    List<Appointment> findByProductCode(String productCode);
    List<Appointment> findByBranchCode(String branchCode);
    List<Appointment> findByCurrency(String currency);
    List<Appointment> findByReference(String reference);
    List<Appointment> findByExpiryDate(LocalDate expiryDate);
    List<Appointment> findByEffectiveDate(LocalDate effectiveDate);
    List<Appointment> findByChannel(String channel);
    List<Appointment> findByReasonCode(String reasonCode);
    List<Appointment> findByExternalId(String externalId);
    List<Appointment> findByRiskBand(String riskBand);
    List<Appointment> findByDueDate(LocalDate dueDate);
    List<Appointment> findByAccountId(String accountId);
    List<Appointment> findByRegion(String region);
    List<Appointment> findByNote(String note);
    List<Appointment> findByApprovedBy(String approvedBy);
    List<Appointment> findByCustomerId(String customerId);
    List<Appointment> findByStatus(String status);
}
